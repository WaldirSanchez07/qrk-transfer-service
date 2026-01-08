package pe.qrk.transfer.out.data.panache;

import io.quarkus.hibernate.orm.panache.PanacheRepositoryBase;
import jakarta.enterprise.context.ApplicationScoped;
import pe.qrk.transfer.out.data.entity.TransferEntity;
import pe.qrk.transfer.out.data.panache.dto.TransferItemViewDto;

import java.util.List;

@ApplicationScoped
public class TransferRepository implements PanacheRepositoryBase<TransferEntity, Long> {

    public List<TransferItemViewDto> findMovementsByAccount(String account) {
        return getEntityManager()
                .createQuery("""
                        SELECT new pe.qrk.transfer.out.data.panache.dto.TransferItemViewDto(
                            t.id,
                            CASE WHEN t.chargeAccount = :account THEN t.chargeCurrency ELSE t.destinationCurrency END,
                            CASE WHEN t.chargeAccount = :account THEN -1 * t.chargeAmount ELSE t.destinationAmount END,
                            t.createDate
                        )
                        FROM TransferEntity t
                        WHERE :account IN (t.chargeAccount, t.destinationAccount)
                        ORDER BY t.createDate DESC
                        """, TransferItemViewDto.class)
                .setParameter("account", account)
                .getResultList();
    }

}
