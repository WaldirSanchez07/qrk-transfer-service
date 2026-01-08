package pe.qrk.transfer.out.data.mapper;

import org.mapstruct.Mapper;
import pe.qrk.transfer.core.domain.model.Account;
import pe.qrk.transfer.out.data.entity.AccountEntity;

@Mapper(componentModel = "cdi")
public interface AccountOutMapper {
    Account map(AccountEntity entity);
}
