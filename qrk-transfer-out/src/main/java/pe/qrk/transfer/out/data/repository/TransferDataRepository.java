package pe.qrk.transfer.out.data.repository;

import jakarta.enterprise.context.ApplicationScoped;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import pe.qrk.shared.utils.DateUtil;
import pe.qrk.transfer.core.in.own.business.dto.response.TransferItemResponseDto;
import pe.qrk.transfer.core.in.own.business.dto.response.TransferResponseDto;
import pe.qrk.transfer.core.domain.model.Transfer;
import pe.qrk.transfer.core.out.data.TransferRepositoryOutPort;
import pe.qrk.transfer.out.data.entity.TransferEntity;
import pe.qrk.transfer.out.data.mapper.TransferOutMapper;
import pe.qrk.transfer.out.data.panache.TransferRepository;

import java.util.List;

@ApplicationScoped
@RequiredArgsConstructor
public class TransferDataRepository implements TransferRepositoryOutPort {
    private final TransferOutMapper transferOutMapper;
    private final TransferRepository transferRepository;

    @Override
    @Transactional
    public TransferResponseDto save(Transfer transfer) {
        TransferEntity entity = transferOutMapper.map(transfer);
        transferRepository.persist(entity);

        return TransferResponseDto.builder()
                .operationNumber(entity.id)
                .amount(String.format("%s %.2f", transfer.currency().getSymbol(), transfer.amount()))
                .date(DateUtil.format(entity.createDate, DateUtil.FORMAT_dd_MM_yyyy))
                .hour(DateUtil.format(entity.createDate, DateUtil.FORMAT_HH_mm_ss))
                .build();
    }

    @Override
    public List<TransferItemResponseDto> movements(String account) {
        return transferRepository.findMovementsByAccount(account).stream()
                .map(transferOutMapper::map)
                .toList();
    }

}
