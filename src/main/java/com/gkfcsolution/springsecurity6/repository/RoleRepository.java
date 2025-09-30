package com.gkfcsolution.springsecurity6.repository;

import com.gkfcsolution.springsecurity6.entity.Role;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

/**
 * Created on 2025 at 12:46
 * File: null.java
 * Project: springsecurity6
 *
 * @author Frank GUEKENG
 * @date 30/09/2025
 * @time 12:46
 */
@Repository
public interface RoleRepository extends JpaRepository<Role, Long> {
    Optional<Role> findByName(String roleName);
}
