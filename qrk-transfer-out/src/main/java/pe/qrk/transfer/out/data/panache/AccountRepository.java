package pe.qrk.transfer.out.data.panache;

import io.quarkus.hibernate.orm.panache.PanacheRepositoryBase;
import jakarta.enterprise.context.ApplicationScoped;
import pe.qrk.transfer.out.data.entity.AccountEntity;

import java.math.BigDecimal;
import java.util.List;

@ApplicationScoped
public class AccountRepository implements PanacheRepositoryBase<AccountEntity, Long> {

    public List<AccountEntity> findByAccountNumber(List<String> accountNumber) {
        return list("accountNumber in ?1", accountNumber);
    }

    public void increaseBalance(BigDecimal amount, Long accountId) {
        update("balance = (balance + ?1) where id = ?2", amount, accountId);
    }

    public void decreaseBalance(BigDecimal amount, Long accountId) {
        update("balance = (balance - ?1) where id = ?2", amount, accountId);
    }

}
