package pe.qrk.transfer.core.in.own.business.dto.response;

import io.quarkus.runtime.annotations.RegisterForReflection;

import java.math.BigDecimal;

@RegisterForReflection
public record TransferItemResponseDto(
        Long operationNumber,
        String currencySymbol,
        BigDecimal amount,
        String date
) {
}
