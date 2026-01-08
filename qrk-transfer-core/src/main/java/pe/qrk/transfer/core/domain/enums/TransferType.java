package pe.qrk.transfer.core.domain.enums;

import pe.qrk.shared.exceptions.BusinessException;

import java.util.Map;
import java.util.stream.Collectors;
import java.util.stream.Stream;

public enum TransferType {
    TRANSFER_OWN("01"),
    TRANSFER_CCE("02");

    private final String code;

    private static final Map<String, TransferType> TRANSFER_TYPES = Stream.of(values())
            .collect(Collectors.toMap(TransferType::getCode, type -> type));

    TransferType(String code) {
        this.code = code;
    }

    public String getCode() {
        return code;
    }

    public static TransferType fromCode(String code) {
        TransferType type = TRANSFER_TYPES.get(code);
        if (type == null) throw new BusinessException("Invalid transfer type");
        return type;
    }

}
