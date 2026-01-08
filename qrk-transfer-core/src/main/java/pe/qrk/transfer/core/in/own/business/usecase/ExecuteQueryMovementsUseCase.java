package pe.qrk.transfer.core.in.own.business.usecase;

import lombok.RequiredArgsConstructor;
import pe.qrk.transfer.core.domain.annotation.UseCase;
import pe.qrk.transfer.core.in.own.business.dto.response.TransferItemResponseDto;
import pe.qrk.transfer.core.in.own.port.ExecuteQueryMovementsInPort;
import pe.qrk.transfer.core.out.data.TransferRepositoryOutPort;

import java.util.List;

@UseCase
@RequiredArgsConstructor
public class ExecuteQueryMovementsUseCase implements ExecuteQueryMovementsInPort {
    private final TransferRepositoryOutPort transferRepositoryOutPort;

    @Override
    public List<TransferItemResponseDto> execute(String account) {
        return transferRepositoryOutPort.movements(account);
    }

}
