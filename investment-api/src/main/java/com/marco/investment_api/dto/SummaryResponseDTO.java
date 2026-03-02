package com.marco.investment_api.dto;

import com.marco.investment_api.model.InvestmentType;
import lombok.Builder;
import lombok.Data;

import java.util.Map;

@Data
@Builder
public class SummaryResponseDTO {

    private Double totalInvested;
    private Map<InvestmentType, Double> totalByType;
    private Long assetCount;
}
