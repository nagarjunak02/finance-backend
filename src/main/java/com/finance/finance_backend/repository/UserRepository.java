package com.finance.finance_backend.repository;

import com.finance.finance_backend.model.User;
import org.springframework.data.jpa.repository.JpaRepository;

public interface UserRepository extends JpaRepository<User, Long> {
}