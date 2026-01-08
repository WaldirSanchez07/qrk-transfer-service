package pe.qrk.transfer.in.handler.dto;

import io.quarkus.runtime.annotations.RegisterForReflection;

@RegisterForReflection
public record ErrorDto(
        String shortMessage,
        String message
) {
}
