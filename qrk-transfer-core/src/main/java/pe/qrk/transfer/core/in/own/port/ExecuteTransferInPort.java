package pe.qrk.transfer.core.in.own.port;

import pe.qrk.transfer.core.in.own.business.dto.request.TransferRequestDto;
import pe.qrk.transfer.core.in.own.business.dto.response.TransferResponseDto;

@FunctionalInterface
public interface ExecuteTransferInPort {
    TransferResponseDto execute(TransferRequestDto request);
}
