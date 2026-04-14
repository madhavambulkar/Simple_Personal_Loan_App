package com.example.loan.service;

import com.example.loan.dto.CreditScoreRequest;
import com.example.loan.dto.CreditScoreResponse;
import com.example.loan.dto.DashboardResponse;
import com.example.loan.dto.EmiDetailsResponse;
import com.example.loan.dto.LoanApplicationRequest;
import com.example.loan.dto.LoanApplicationResponse;
import com.example.loan.exception.ApiException;
import com.example.loan.model.CreditProfile;
import com.example.loan.model.EmiDetails;
import com.example.loan.model.LoanApplication;
import com.example.loan.model.LoanStatus;
import com.example.loan.model.User;
import com.example.loan.repository.CreditProfileRepository;
import com.example.loan.repository.LoanApplicationRepository;
import com.example.loan.repository.UserRepository;
import com.example.loan.security.UserPrincipal;
import java.util.List;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class LoanService {
    private final LoanApplicationRepository loanApplicationRepository;
    private final UserRepository userRepository;
    private final CreditProfileRepository creditProfileRepository;
    private final CreditScoreService creditScoreService;
    private final EmiService emiService;

    public LoanService(
            LoanApplicationRepository loanApplicationRepository,
            UserRepository userRepository,
            CreditProfileRepository creditProfileRepository,
            CreditScoreService creditScoreService,
            EmiService emiService
    ) {
        this.loanApplicationRepository = loanApplicationRepository;
        this.userRepository = userRepository;
        this.creditProfileRepository = creditProfileRepository;
        this.creditScoreService = creditScoreService;
        this.emiService = emiService;
    }

    @Transactional
    public LoanApplicationResponse apply(LoanApplicationRequest request, UserPrincipal principal) {
        User user = userRepository.findById(principal.getId())
                .orElseThrow(() -> new ApiException(HttpStatus.NOT_FOUND, "User not found"));

        CreditScoreRequest creditRequest = new CreditScoreRequest(
                request.income(),
                request.existingLoans(),
                request.latePayments(),
                request.employmentType()
        );
        CreditScoreResponse creditScore = creditScoreService.calculate(creditRequest);
        double interestRate = Double.parseDouble(creditScore.interestRate().replace("%", ""));
        LoanStatus status = determineStatus(creditScore.creditScore(), request.amount(), creditScore.eligibleLoanAmount());

        CreditProfile profile = creditProfileRepository.findByUser(user).orElseGet(CreditProfile::new);
        profile.setUser(user);
        profile.setScore(creditScore.creditScore());
        profile.setRiskLevel(creditScore.riskLevel());
        profile.setEligibleLoanAmount(creditScore.eligibleLoanAmount());
        profile.setInterestRate(interestRate);
        creditProfileRepository.save(profile);

        LoanApplication loan = new LoanApplication();
        loan.setUser(user);
        loan.setAmount(request.amount());
        loan.setTenure(request.tenure());
        loan.setStatus(status);
        loan.setInterestRate(interestRate);
        loan.setMaxLoanAmount(creditScore.eligibleLoanAmount());

        if (status == LoanStatus.APPROVED) {
            EmiDetails emiDetails = new EmiDetails();
            emiDetails.setLoanApplication(loan);
            emiDetails.setTenure(request.tenure());
            emiDetails.setEmiAmount(emiService.calculateEmi(request.amount(), interestRate, request.tenure()));
            loan.setEmiDetails(emiDetails);
        }

        return toResponse(loanApplicationRepository.save(loan));
    }

    public DashboardResponse dashboard(UserPrincipal principal) {
        User user = userRepository.findById(principal.getId())
                .orElseThrow(() -> new ApiException(HttpStatus.NOT_FOUND, "User not found"));
        List<LoanApplicationResponse> loans = loanApplicationRepository.findByUserOrderByIdDesc(user)
                .stream()
                .map(this::toResponse)
                .toList();
        return new DashboardResponse(loans);
    }

    private LoanStatus determineStatus(int score, double requestedAmount, double eligibleAmount) {
        if (score < 600 || requestedAmount > eligibleAmount) {
            return LoanStatus.REJECTED;
        }
        return LoanStatus.APPROVED;
    }

    private LoanApplicationResponse toResponse(LoanApplication loan) {
        return new LoanApplicationResponse(
                loan.getId(),
                loan.getAmount(),
                loan.getTenure(),
                loan.getStatus(),
                loan.getInterestRate(),
                loan.getMaxLoanAmount(),
                toEmiResponse(loan.getEmiDetails())
        );
    }

    private EmiDetailsResponse toEmiResponse(EmiDetails emiDetails) {
        if (emiDetails == null) {
            return null;
        }
        return new EmiDetailsResponse(emiDetails.getId(), emiDetails.getEmiAmount(), emiDetails.getTenure());
    }
}
