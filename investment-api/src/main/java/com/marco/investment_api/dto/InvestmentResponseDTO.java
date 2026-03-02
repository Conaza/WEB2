package com.marco.investment_api.dto;

import com.marco.investment_api.model.InvestmentType;
import lombok.Builder;
import lombok.Data;

import java.time.LocalDate;

@Data
@Builder
public class InvestmentResponseDTO {

    private Long id;
    private InvestmentType type;
    private String symbol;
    private Double quantity;
    private Double purchasePrice;
    private LocalDate purchaseDate;
}