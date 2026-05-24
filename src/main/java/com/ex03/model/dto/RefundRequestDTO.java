package com.ex03.model.dto;

import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Positive;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class RefundRequestDTO {
    @Pattern(
            regexp = "^[A-Z0-9]+$",
            message = "code ko hợp lệ"
    )
    private String transactionCode;

    @Positive
    private Double amount;
}
