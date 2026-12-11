package com.investorhub.investor;

import java.util.Optional;
import java.util.UUID;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;

public interface InvestorRepository extends JpaRepository<Investor, UUID>, JpaSpecificationExecutor<Investor> {
    Optional<Investor> findByEmailIgnoreCase(String email);
}
