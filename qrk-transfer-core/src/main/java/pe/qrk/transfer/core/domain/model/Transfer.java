package pe.qrk.transfer.core.domain.model;

import lombok.Builder;
import pe.qrk.transfer.core.domain.enums.CurrencyType;
import pe.qrk.transfer.core.domain.enums.TransferType;

import java.math.BigDecimal;

@Builder
public record Transfer(
        Long id,
        TransferType transferType,
        CurrencyType currency,
        CurrencyType chargeCurrency,
        CurrencyType destinationCurrency,
        String chargeAccount,
        String destinationAccount,
        BigDecimal exchangeRate,
        BigDecimal amount,
        BigDecimal chargeAmount,
        BigDecimal destinationAmount
) {
}
