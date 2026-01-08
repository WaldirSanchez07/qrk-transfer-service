package pe.qrk.transfer.in.web.own.mapper;

import org.mapstruct.Mapper;
import pe.qrk.transfer.core.in.own.business.dto.request.TransferRequestDto;
import pe.qrk.transfer.in.web.own.dto.TransferOwnRequestDto;

@Mapper(componentModel = "cdi")
public interface TransferOwnWebMapper {

    TransferRequestDto map(TransferOwnRequestDto source);

}
