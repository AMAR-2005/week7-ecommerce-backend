package com.ecommerce.model.dto;

import com.ecommerce.model.enums.Role;
import lombok.Data;
import java.time.LocalDateTime;

@Data
public class UserDTO {
    private Long id;
    private String email;
    private String name;
    private Role role;
    private LocalDateTime createdAt;
}
