package com.marco.investment_api.repository;

import com.marco.investment_api.model.Investment;
import com.marco.investment_api.model.InvestmentType;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface InvestmentRepository extends JpaRepository<Investment, Long> {

    List<Investment> findByType(InvestmentType type);
}
