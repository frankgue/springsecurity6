package com.gkfcsolution.springsecurity6.entity.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * Created on 2025 at 12:57
 * File: null.java
 * Project: springsecurity6
 *
 * @author Frank GUEKENG
 * @date 30/09/2025
 * @time 12:57
 */
@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class UserModel {
    private String email;
    private String password;
}
