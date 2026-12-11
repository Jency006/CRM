package com.investorhub.automation;

import java.util.Optional;
import java.util.UUID;
import org.springframework.data.jpa.repository.JpaRepository;

public interface AutomationEventRepository extends JpaRepository<AutomationEvent, UUID> {
    Optional<AutomationEvent> findByEventKey(String eventKey);
}
