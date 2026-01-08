package pe.qrk.transfer.core.out.external.exchangerate.dto;

import java.math.BigDecimal;

public record ExchangeRateResponseDto(
        BigDecimal compra,
        BigDecimal venta
) {
}
