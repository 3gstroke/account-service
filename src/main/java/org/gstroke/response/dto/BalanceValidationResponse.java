package org.gstroke.response.dto;

public record BalanceValidationResponse(
        String accountNumber,
        boolean sufficient
) {}