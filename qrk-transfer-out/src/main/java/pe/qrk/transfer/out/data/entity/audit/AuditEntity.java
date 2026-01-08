package pe.qrk.transfer.out.data.entity.audit;

import jakarta.persistence.Column;
import jakarta.persistence.MappedSuperclass;
import jakarta.persistence.PrePersist;
import jakarta.persistence.PreUpdate;

import java.time.LocalDateTime;

@MappedSuperclass
public abstract class AuditEntity {
    @Column(name = "CREATE_DATE", columnDefinition = "TIMESTAMP", updatable = false)
    public LocalDateTime createDate;

    @Column(name = "UPDATE_DATE", columnDefinition = "TIMESTAMP")
    public LocalDateTime updateDate;

    @PrePersist
    protected void onCreate() {
        createDate = LocalDateTime.now();
        updateDate = LocalDateTime.now();
    }

    @PreUpdate
    protected void onUpdate() {
        updateDate = LocalDateTime.now();
    }
}
