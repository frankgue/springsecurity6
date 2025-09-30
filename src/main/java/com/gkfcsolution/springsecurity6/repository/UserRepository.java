package com.gkfcsolution.springsecurity6.repository;

import com.gkfcsolution.springsecurity6.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

/**
 * Created on 2025 at 11:52
 * File: null.java
 * Project: springsecurity6
 *
 * @author Frank GUEKENG
 * @date 30/09/2025
 * @time 11:52
 */
@Repository
public interface UserRepository extends JpaRepository<User, Long> {
    Optional<User> findByEmail(String email);
}
