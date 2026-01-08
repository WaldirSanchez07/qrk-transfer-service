package pe.qrk.transfer.core.domain.enums;

import pe.qrk.shared.exceptions.BusinessException;

import java.util.Map;
import java.util.stream.Collectors;
import java.util.stream.Stream;

public enum CurrencyType {
    PEN(1, "S/", "Soles"),
    USD(2, "$", "Dolares");

    private final Integer code;
    private final String symbol;
    private final String description;

    private static final Map<Integer, CurrencyType> CURRENCY_TYPES = Stream.of(values())
            .collect(Collectors.toMap(CurrencyType::getCode, type -> type));

    CurrencyType(Integer code, String symbol, String description) {
        this.code = code;
        this.symbol = symbol;
        this.description = description;
    }

    public Integer getCode() {
        return code;
    }

    public String getSymbol() {
        return symbol;
    }

    public String getDescription() {
        return description;
    }

    public static CurrencyType fromCode(Integer code) {
        CurrencyType type = CURRENCY_TYPES.get(code);
        if (type == null) throw new BusinessException("Invalid currency type");
        return type;
    }

}
