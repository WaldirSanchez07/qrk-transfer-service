package pe.qrk.transfer.core.out.external.exchangerate;

import pe.qrk.transfer.core.out.external.exchangerate.dto.ExchangeRateResponseDto;

public interface ExchangeRateOutPort {
    ExchangeRateResponseDto getExchangeRate(String date);
}
