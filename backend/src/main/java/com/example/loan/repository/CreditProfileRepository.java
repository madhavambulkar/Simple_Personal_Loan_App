package com.example.loan.repository;

import com.example.loan.model.CreditProfile;
import com.example.loan.model.User;
import java.util.Optional;
import org.springframework.data.jpa.repository.JpaRepository;

public interface CreditProfileRepository extends JpaRepository<CreditProfile, Long> {
    Optional<CreditProfile> findByUser(User user);
}
