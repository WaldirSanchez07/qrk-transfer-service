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
@Table(name = "TBL_TRANSFER")
public class TransferEntity extends AuditEntity {
    @Id
    @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "TBL_TRANSFER_GEN")
    @SequenceGenerator(name = "TBL_TRANSFER_GEN", sequenceName = "TBL_TRANSFER_SEQ", allocationSize = 1)
    @Column(name = "TRANSFER_ID")
    public Long id;

    @Column(name = "TRANSFER_TYPE", columnDefinition = "CHAR(2)")
    @JdbcTypeCode(Types.CHAR)
    public String transferType;

    @Column(name = "CURRENCY", columnDefinition = "CHAR(3)")
    @JdbcTypeCode(Types.CHAR)
    public String currency;

    @Column(name = "CHARGE_CURRENCY", columnDefinition = "CHAR(3)")
    @JdbcTypeCode(Types.CHAR)
    public String chargeCurrency;

    @Column(name = "DESTINATION_CURRENCY", columnDefinition = "CHAR(3)")
    @JdbcTypeCode(Types.CHAR)
    public String destinationCurrency;

    @Column(name = "CHARGE_ACCOUNT", columnDefinition = "VARCHAR(20)")
    public String chargeAccount;

    @Column(name = "DESTINATION_ACCOUNT", columnDefinition = "VARCHAR(20)")
    public String destinationAccount;

    @Column(name = "EXCHANGE_RATE", columnDefinition = "DECIMAL(18,6)")
    public BigDecimal exchangeRate;

    @Column(name = "AMOUNT", columnDefinition = "DECIMAL(18,6)")
    public BigDecimal amount;

    @Column(name = "CHARGE_AMOUNT", columnDefinition = "DECIMAL(18,6)")
    public BigDecimal chargeAmount;

    @Column(name = "DESTINATION_AMOUNT", columnDefinition = "DECIMAL(18,6)")
    public BigDecimal destinationAmount;
}
