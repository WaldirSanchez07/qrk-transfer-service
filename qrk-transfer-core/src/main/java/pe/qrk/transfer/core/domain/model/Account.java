package pe.qrk.transfer.core.domain.model;

import pe.qrk.transfer.core.domain.enums.CurrencyType;

import java.math.BigDecimal;
import java.time.LocalDateTime;

public record Account(
        Long id,
        String cardNumber,
        String accountNumber,
        CurrencyType currency,
        BigDecimal balance,
        LocalDateTime createDate,
        LocalDateTime updateDate
) {
}
