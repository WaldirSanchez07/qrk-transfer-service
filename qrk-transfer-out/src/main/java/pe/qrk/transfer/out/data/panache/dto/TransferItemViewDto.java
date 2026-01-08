package pe.qrk.transfer.out.data.panache.dto;

import io.quarkus.runtime.annotations.RegisterForReflection;

import java.math.BigDecimal;
import java.time.LocalDateTime;

@RegisterForReflection
public record TransferItemViewDto(
        Long operationNumber,
        String currency,
        BigDecimal amount,
        LocalDateTime date
) {
}
