package com.marco.investment_api.dto;

import com.marco.investment_api.model.InvestmentType;
import jakarta.validation.constraints.*;
import lombok.Data;

import java.time.LocalDate;

@Data
public class InvestmentRequestDTO {

    @NotNull(message = "Type is required")
    private InvestmentType type;

    @NotBlank(message = "Symbol is required")
    private String symbol;

    @NotNull
    @Positive(message = "Quantity must be positive")
    private Double quantity;

    @NotNull
    @Positive(message = "Purchase price must be positive")
    private Double purchasePrice;

    @NotNull(message = "Purchase date is required")
    private LocalDate purchaseDate;
}