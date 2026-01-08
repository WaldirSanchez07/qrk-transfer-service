package pe.qrk.transfer.out.data.mapper;

import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import pe.qrk.shared.utils.DateUtil;
import pe.qrk.transfer.core.in.own.business.dto.response.TransferItemResponseDto;
import pe.qrk.transfer.core.domain.enums.CurrencyType;
import pe.qrk.transfer.core.domain.model.Transfer;
import pe.qrk.transfer.out.data.entity.TransferEntity;
import pe.qrk.transfer.out.data.panache.dto.TransferItemViewDto;

@Mapper(componentModel = "cdi")
public interface TransferOutMapper {
    @Mapping(target = "transferType", expression = "java(transfer.transferType().getCode())")
    TransferEntity map(Transfer transfer);

    default TransferItemResponseDto map(TransferItemViewDto transfer) {
        return new TransferItemResponseDto(
                transfer.operationNumber(),
                CurrencyType.valueOf(transfer.currency()).getSymbol(),
                transfer.amount(),
                DateUtil.format(transfer.date(), DateUtil.FORMAT_dd_MM_yyyy_HH_mm_ss)
        );
    }

}
