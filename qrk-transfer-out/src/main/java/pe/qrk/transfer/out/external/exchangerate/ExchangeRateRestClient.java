package pe.qrk.transfer.out.external.exchangerate;

import jakarta.ws.rs.GET;
import jakarta.ws.rs.Path;
import jakarta.ws.rs.PathParam;
import org.eclipse.microprofile.rest.client.inject.RegisterRestClient;
import pe.qrk.transfer.core.out.external.exchangerate.dto.ExchangeRateResponseDto;

@RegisterRestClient(configKey = "exchange-rate")
public interface ExchangeRateRestClient {

    @GET
    @Path("/tipo-cambio/{date}.json")
    ExchangeRateResponseDto getExchangeRate(@PathParam("date") String date);

}
