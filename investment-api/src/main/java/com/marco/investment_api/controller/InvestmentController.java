package com.marco.investment_api.controller;

import com.marco.investment_api.dto.*;
import com.marco.investment_api.model.InvestmentType;
import com.marco.investment_api.service.InvestmentService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;
import org.springframework.http.ResponseEntity;
import org.springframework.http.HttpStatus;
import jakarta.validation.Valid;

import java.util.List;

@CrossOrigin(origins = "http://localhost:3000")
@RestController
@RequestMapping("/investments")
@RequiredArgsConstructor
public class InvestmentController {

    private final InvestmentService service;

    @PostMapping
    public ResponseEntity<InvestmentResponseDTO> create(
            @Valid @RequestBody InvestmentRequestDTO dto) {

        return ResponseEntity
                .status(HttpStatus.CREATED)
                .body(service.create(dto));
    }

    @GetMapping
    public ResponseEntity<List<InvestmentResponseDTO>> list(
            @RequestParam(required = false) InvestmentType type) {

        return ResponseEntity.ok(service.list(type));
    }

    @PutMapping("/{id}")
    public ResponseEntity<InvestmentResponseDTO> update(
            @PathVariable Long id,
            @Valid @RequestBody InvestmentRequestDTO dto) {

        return ResponseEntity.ok(service.update(id, dto));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {

        service.delete(id);
        return ResponseEntity.noContent().build();
    }

    @GetMapping("/summary")
    public ResponseEntity<SummaryResponseDTO> summary() {

        return ResponseEntity.ok(service.summary());
    }
}

