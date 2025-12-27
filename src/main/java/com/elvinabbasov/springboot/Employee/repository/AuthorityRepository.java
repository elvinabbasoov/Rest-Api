package com.elvinabbasov.springboot.Employee.repository;

import com.elvinabbasov.springboot.Employee.entity.Authority;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface AuthorityRepository extends JpaRepository<Authority, Long> {
    Optional<Authority> findByAuthority(String authority);
}
