package com.investorhub.user;

import java.util.Optional;
import org.springframework.data.jpa.repository.JpaRepository;

public interface RoleRepository extends JpaRepository<Role, java.util.UUID> {
    Optional<Role> findByName(String name);
}

