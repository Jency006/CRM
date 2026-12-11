package com.investorhub.investor;

import java.util.UUID;

public class InvestorNotFoundException extends RuntimeException {
    public InvestorNotFoundException(UUID id) {
        super("Investor not found: " + id);
    }
}
