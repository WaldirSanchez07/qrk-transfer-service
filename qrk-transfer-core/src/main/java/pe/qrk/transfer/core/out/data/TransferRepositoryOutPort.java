package pe.qrk.transfer.core.out.data;

import pe.qrk.transfer.core.in.own.business.dto.response.TransferItemResponseDto;
import pe.qrk.transfer.core.in.own.business.dto.response.TransferResponseDto;
import pe.qrk.transfer.core.domain.model.Transfer;

import java.util.List;

public interface TransferRepositoryOutPort {
    TransferResponseDto save(Transfer transfer);
    List<TransferItemResponseDto> movements(String account);
}
