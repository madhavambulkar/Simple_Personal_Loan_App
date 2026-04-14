package com.example.loan.repository;

import com.example.loan.model.EmiDetails;
import org.springframework.data.jpa.repository.JpaRepository;

public interface EmiDetailsRepository extends JpaRepository<EmiDetails, Long> {
}
