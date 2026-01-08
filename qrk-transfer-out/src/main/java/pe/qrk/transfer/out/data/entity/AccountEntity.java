package pe.qrk.transfer.out.data.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.SequenceGenerator;
import jakarta.persistence.Table;
import org.hibernate.annotations.JdbcTypeCode;
import pe.qrk.transfer.out.data.entity.audit.AuditEntity;

import java.math.BigDecimal;
import java.sql.Types;

@Entity
@Table(name = "TBL_ACCOUNT")
public class AccountEntity extends AuditEntity {
    @Id
    @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "TBL_ACCOUNT_GEN")
    @SequenceGenerator(name = "TBL_ACCOUNT_GEN", sequenceName = "TBL_ACCOUNT_SEQ", allocationSize = 1)
    @Column(name = "ACCOUNT_ID")
    public Long id;

    @Column(name = "CARD_NUMBER", columnDefinition = "VARCHAR(16)")
    public String cardNumber;

    @Column(name = "ACCOUNT_NUMBER", columnDefinition = "VARCHAR(20)")
    public String accountNumber;

    @Column(name = "CURRENCY", columnDefinition = "CHAR(3)")
    @JdbcTypeCode(Types.CHAR)
    public String currency;

    @Column(name = "BALANCE", columnDefinition = "DECIMAL(18,6)")
    public BigDecimal balance;
}
