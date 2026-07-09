package com.financepro.financepro.repository;

import com.financepro.financepro.entity.EligibilityResult;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.Optional;


public interface EligibilityResultRepository
        extends JpaRepository<EligibilityResult, Long> {
	Optional<EligibilityResult>
	findByLoanApplicationLoanApplicationId(Long loanId);
}