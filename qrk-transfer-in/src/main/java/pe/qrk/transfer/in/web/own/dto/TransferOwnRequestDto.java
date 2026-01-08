package pe.qrk.transfer.in.web.own.dto;

import io.quarkus.runtime.annotations.RegisterForReflection;
import jakarta.validation.constraints.AssertTrue;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Pattern;

import java.math.BigDecimal;

@RegisterForReflection
public record TransferOwnRequestDto(
        @NotNull(message = "La cuenta origen es requerida")
        @NotBlank(message = "La cuenta origen es requerida")
        @Pattern(regexp = "^100[0-9]{7}$", message = "La cuenta origen tiene el formato incorrecto")
        String accountNumber,

        @NotNull(message = "La cuenta origen es requerida")
        @NotBlank(message = "La cuenta destino es requerida")
        @Pattern(regexp = "^100[0-9]{7}$", message = "La cuenta destino tiene el formato incorrecto")
        String destinationAccountNumber,

        @NotNull(message = "El monto es requerido")
        BigDecimal amount,

        @NotNull(message = "La cuenta origen es requerida")
        @NotBlank(message = "La moneda es requerida")
        String currency
) {

    @AssertTrue(message = "Las cuentas de origen y destino no pueden ser iguales")
    public boolean isDifferentAccountNumbers() {
        return !accountNumber.equals(destinationAccountNumber);
    }

}
