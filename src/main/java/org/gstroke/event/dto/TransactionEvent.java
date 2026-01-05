package org.gstroke.event.dto;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.UUID;

public record TransactionEvent(
        UUID transactionId,
        String fromAccount,
        String toAccount,
        BigDecimal amount,
        String status,
        LocalDateTime timestamp,
        String correlationId
) {}
