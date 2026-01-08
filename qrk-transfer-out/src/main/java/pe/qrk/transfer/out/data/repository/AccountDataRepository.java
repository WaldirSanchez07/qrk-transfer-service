package pe.qrk.transfer.out.data.repository;

import jakarta.enterprise.context.ApplicationScoped;
import lombok.RequiredArgsConstructor;
import pe.qrk.transfer.core.domain.model.Account;
import pe.qrk.transfer.core.out.data.AccountRepositoryOutPort;
import pe.qrk.transfer.out.data.mapper.AccountOutMapper;
import pe.qrk.transfer.out.data.panache.AccountRepository;

import java.math.BigDecimal;
import java.util.List;

@ApplicationScoped
@RequiredArgsConstructor
public class AccountDataRepository implements AccountRepositoryOutPort {
    private final AccountRepository accountRepository;
    private final AccountOutMapper accountOutMapper;

    @Override
    public List<Account> findByAccountNumber(List<String> accountNumber) {
        return accountRepository.findByAccountNumber(accountNumber).stream().map(accountOutMapper::map).toList();
    }

    @Override
    public void increaseBalance(BigDecimal amount, Long accountId) {
        accountRepository.increaseBalance(amount, accountId);
    }

    @Override
    public void decreaseBalance(BigDecimal amount, Long accountId) {
        accountRepository.decreaseBalance(amount, accountId);
    }

}
