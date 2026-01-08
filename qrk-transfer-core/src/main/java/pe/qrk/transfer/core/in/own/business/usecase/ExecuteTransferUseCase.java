package pe.qrk.transfer.core.in.own.business.usecase;

import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import pe.qrk.shared.exceptions.BusinessException;
import pe.qrk.transfer.core.domain.annotation.UseCase;
import pe.qrk.transfer.core.in.own.business.dto.request.TransferRequestDto;
import pe.qrk.transfer.core.in.own.business.dto.response.TransferResponseDto;
import pe.qrk.transfer.core.domain.enums.CurrencyType;
import pe.qrk.transfer.core.domain.enums.TransferType;
import pe.qrk.transfer.core.domain.model.Account;
import pe.qrk.transfer.core.domain.model.Transfer;
import pe.qrk.transfer.core.in.own.port.ExecuteTransferInPort;
import pe.qrk.transfer.core.out.data.AccountRepositoryOutPort;
import pe.qrk.transfer.core.out.data.TransferRepositoryOutPort;
import pe.qrk.transfer.core.out.external.exchangerate.ExchangeRateOutPort;
import pe.qrk.transfer.core.out.external.exchangerate.dto.ExchangeRateResponseDto;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.time.LocalDate;
import java.util.List;

@UseCase
@RequiredArgsConstructor
@Slf4j
public class ExecuteTransferUseCase implements ExecuteTransferInPort {
    private final TransferRepositoryOutPort transferRepositoryOutPort;
    private final AccountRepositoryOutPort accountRepositoryOutPort;
    private final ExchangeRateOutPort exchangeRateOutPort;

    @Override
    @Transactional
    public TransferResponseDto execute(TransferRequestDto request) {
        CurrencyType currency = CurrencyType.valueOf(request.currency());
        List<String> accountNumbers = List.of(request.accountNumber(), request.destinationAccountNumber());
        List<Account> accounts = accountRepositoryOutPort.findByAccountNumber(accountNumbers);

        Account chargeAccount = findAccount(accounts, request.accountNumber(), "La cuenta origen es invalida");
        Account destinationAccount = findAccount(accounts, request.destinationAccountNumber(), "La cuenta destino es invalida");
        verifyAccountCurrencies(request.currency(), chargeAccount.currency(), destinationAccount.currency());

        BigDecimal chargeAmount = request.amount();
        BigDecimal destinationAmount = request.amount();
        BigDecimal exchangeRate = BigDecimal.ZERO;

        if (!chargeAccount.currency().equals(destinationAccount.currency())) {
            exchangeRate = getExchangeRate(chargeAccount.currency(), destinationAccount.currency());
            chargeAmount = calculateAmount(currency, chargeAccount.currency(), exchangeRate, request.amount());
            destinationAmount = calculateAmount(currency, destinationAccount.currency(), exchangeRate, request.amount());
        }

        verifyAvailableBalance(chargeAccount.balance(), chargeAmount);

        accountRepositoryOutPort.decreaseBalance(chargeAmount, chargeAccount.id());
        accountRepositoryOutPort.increaseBalance(destinationAmount, destinationAccount.id());

        Transfer transfer = Transfer.builder()
                .transferType(TransferType.TRANSFER_OWN)
                .currency(currency)
                .chargeCurrency(chargeAccount.currency())
                .destinationCurrency(destinationAccount.currency())
                .chargeAccount(chargeAccount.accountNumber())
                .destinationAccount(destinationAccount.accountNumber())
                .exchangeRate(exchangeRate)
                .amount(request.amount())
                .chargeAmount(chargeAmount)
                .destinationAmount(destinationAmount)
                .build();

        return transferRepositoryOutPort.save(transfer);
    }

    private Account findAccount(List<Account> accounts, String accountNumber, String errorMessage) {
        return accounts.stream()
                .filter(a -> a.accountNumber().equals(accountNumber))
                .findFirst()
                .orElseThrow(() -> new BusinessException(errorMessage));
    }

    private BigDecimal getExchangeRate(CurrencyType originCurrency, CurrencyType destinationCurrency) {
        ExchangeRateResponseDto exchangeRate = exchangeRateOutPort.getExchangeRate(LocalDate.now().toString());
        log.info("Exchange rate sale: [{}] - purchase: [{}]", exchangeRate.venta(), exchangeRate.compra());

        return originCurrency.equals(CurrencyType.PEN) && destinationCurrency.equals(CurrencyType.USD)
                ? exchangeRate.venta()
                : exchangeRate.compra();
    }

    private void verifyAccountCurrencies(String currency, CurrencyType chargeCurrency, CurrencyType destinationCurrency) {
        if (!currency.equals(destinationCurrency.name()) && chargeCurrency.equals(destinationCurrency))
            throw new BusinessException("No se permite cambiar la moneda para cuentas de la misma moneda");
    }

    private void verifyAvailableBalance(BigDecimal balance, BigDecimal amount) {
        if (balance.compareTo(amount) < 0) throw new BusinessException("Saldo insuficiente para esta operacion");
    }

    private BigDecimal calculateAmount(
            CurrencyType currency, CurrencyType accountCurrency, BigDecimal exchangeRate, BigDecimal amount
    ) {
        if (!currency.equals(accountCurrency)) {
            if (currency.equals(CurrencyType.PEN) && accountCurrency.equals(CurrencyType.USD)) {
                return amount.divide(exchangeRate, 2, RoundingMode.HALF_UP); // SALE
            } else if (currency.equals(CurrencyType.USD) && accountCurrency.equals(CurrencyType.PEN)) {
                return amount.multiply(exchangeRate).setScale(2, RoundingMode.HALF_UP); // PURCHASE
            }
        }
        return amount;
    }

}
