package pe.qrk.transfer.core.in.own.port;

import pe.qrk.transfer.core.in.own.business.dto.response.TransferItemResponseDto;

import java.util.List;

@FunctionalInterface
public interface ExecuteQueryMovementsInPort {
    List<TransferItemResponseDto> execute(String account);
}
