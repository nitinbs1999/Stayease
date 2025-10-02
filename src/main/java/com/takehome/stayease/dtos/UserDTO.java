package com.takehome.stayease.dtos;

import lombok.*;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class UserDTO {
    private Long id;
    private String email;
    private String firstName;
    private String lastName;
    private String role; // "USER", "HOTEL_MANAGER", "ADMIN"
}
