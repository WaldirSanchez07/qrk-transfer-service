package pe.qrk.transfer.core.in.own.business.dto.response;

import io.quarkus.runtime.annotations.RegisterForReflection;
import lombok.Builder;

@RegisterForReflection
@Builder
public record TransferResponseDto(
        Long operationNumber,
        String amount,
        String date,
        String hour
) {
}
