package pe.qrk.transfer.core.out.data;

import pe.qrk.transfer.core.domain.model.Account;

import java.math.BigDecimal;
import java.util.List;

public interface AccountRepositoryOutPort {
    List<Account> findByAccountNumber(List<String> accountNumber);

    void increaseBalance(BigDecimal amount, Long accountId);

    void decreaseBalance(BigDecimal amount, Long accountId);
}
