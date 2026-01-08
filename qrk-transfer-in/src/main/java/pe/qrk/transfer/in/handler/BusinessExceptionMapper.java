package pe.qrk.transfer.in.handler;

import jakarta.enterprise.context.ApplicationScoped;
import jakarta.ws.rs.core.Response;
import jakarta.ws.rs.ext.ExceptionMapper;
import jakarta.ws.rs.ext.Provider;
import lombok.extern.slf4j.Slf4j;
import pe.qrk.shared.exceptions.BusinessException;
import pe.qrk.transfer.in.handler.dto.ErrorDto;

@Provider
@ApplicationScoped
@Slf4j
public class BusinessExceptionMapper implements ExceptionMapper<BusinessException> {

    @Override
    public Response toResponse(BusinessException ex) {
        log.error("Business error: {}", ex.getMessage(), ex);
        return Response.status(Response.Status.BAD_REQUEST)
                .entity(new ErrorDto("Error de aplicación", ex.getMessage()))
                .build();
    }

}
