package pe.qrk.transfer.core.in.own.business.dto.request;

import java.math.BigDecimal;

public record TransferRequestDto(
        String accountNumber,
        String destinationAccountNumber,
        BigDecimal amount,
        String currency
) {
}
