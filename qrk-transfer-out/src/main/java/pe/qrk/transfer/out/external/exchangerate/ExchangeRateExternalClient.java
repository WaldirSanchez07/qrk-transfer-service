package pe.qrk.transfer.out.external.exchangerate;

import jakarta.enterprise.context.ApplicationScoped;
import org.eclipse.microprofile.rest.client.inject.RestClient;
import pe.qrk.transfer.core.out.external.exchangerate.ExchangeRateOutPort;
import pe.qrk.transfer.core.out.external.exchangerate.dto.ExchangeRateResponseDto;

@ApplicationScoped
public class ExchangeRateExternalClient implements ExchangeRateOutPort {
    @RestClient
    ExchangeRateRestClient exchangeRateRestClient;

    @Override
    public ExchangeRateResponseDto getExchangeRate(String date) {
        return exchangeRateRestClient.getExchangeRate(date);
    }

}
