package pe.qrk.transfer.in.handler;

import jakarta.enterprise.context.ApplicationScoped;
import jakarta.validation.ConstraintViolationException;
import jakarta.ws.rs.core.Response;
import jakarta.ws.rs.ext.ExceptionMapper;
import jakarta.ws.rs.ext.Provider;
import pe.qrk.transfer.in.handler.dto.ErrorDto;

@Provider
@ApplicationScoped
public class DataValidationExceptionMapper implements ExceptionMapper<ConstraintViolationException> {

    @Override
    public Response toResponse(ConstraintViolationException ex) {
        var error = ex.getConstraintViolations().stream().findFirst().get();

        return Response.status(Response.Status.BAD_REQUEST)
                .entity(new ErrorDto("Datos incorrectos", error.getMessage()))
                .build();
    }

}
