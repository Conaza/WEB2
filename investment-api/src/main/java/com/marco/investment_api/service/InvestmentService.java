package com.marco.investment_api.service;

import com.marco.investment_api.dto.*;
import com.marco.investment_api.model.*;
import com.marco.investment_api.repository.InvestmentRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.*;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class InvestmentService {

    private final InvestmentRepository repository;

    public InvestmentResponseDTO create(InvestmentRequestDTO dto) {

        Investment investment = Investment.builder()
                .type(dto.getType())
                .symbol(dto.getSymbol())
                .quantity(dto.getQuantity())
                .purchasePrice(dto.getPurchasePrice())
                .purchaseDate(dto.getPurchaseDate())
                .build();

        repository.save(investment);

        return toDTO(investment);
    }

    public List<InvestmentResponseDTO> list(InvestmentType type) {

        List<Investment> list =
                (type == null)
                        ? repository.findAll()
                        : repository.findByType(type);

        return list.stream().map(this::toDTO).toList();
    }

    public SummaryResponseDTO summary() {

        List<Investment> list = repository.findAll();

        double total = list.stream()
                .mapToDouble(i -> i.getQuantity() * i.getPurchasePrice())
                .sum();

        Map<InvestmentType, Double> byType =
                list.stream().collect(Collectors.groupingBy(
                        Investment::getType,
                        Collectors.summingDouble(
                                i -> i.getQuantity() * i.getPurchasePrice()
                        )
                ));

        return SummaryResponseDTO.builder()
                .totalInvested(total)
                .totalByType(byType)
                .assetCount((long) list.size())
                .build();
    }

    private InvestmentResponseDTO toDTO(Investment i) {
        return InvestmentResponseDTO.builder()
                .id(i.getId())
                .type(i.getType())
                .symbol(i.getSymbol())
                .quantity(i.getQuantity())
                .purchasePrice(i.getPurchasePrice())
                .purchaseDate(i.getPurchaseDate())
                .build();
    }

    public InvestmentResponseDTO update(Long id, InvestmentRequestDTO dto) {

    Investment investment = repository.findById(id)
            .orElseThrow(() -> new RuntimeException("Investment not found"));

    investment.setType(dto.getType());
    investment.setSymbol(dto.getSymbol());
    investment.setQuantity(dto.getQuantity());
    investment.setPurchasePrice(dto.getPurchasePrice());
    investment.setPurchaseDate(dto.getPurchaseDate());

    repository.save(investment);

    return toDTO(investment);
}

public void delete(Long id) {

    if (!repository.existsById(id)) {
        throw new RuntimeException("Investment not found");
    }

    repository.deleteById(id);
}
}
