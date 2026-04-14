package com.example.loan.repository;

import com.example.loan.model.LoanApplication;
import com.example.loan.model.User;
import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;

public interface LoanApplicationRepository extends JpaRepository<LoanApplication, Long> {
    List<LoanApplication> findByUserOrderByIdDesc(User user);
}
