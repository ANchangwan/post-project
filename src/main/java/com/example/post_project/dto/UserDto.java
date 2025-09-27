package com.example.post_project.dto;


import lombok.*;

@Builder
@NoArgsConstructor
@AllArgsConstructor
@Getter @Setter
public class UserDto {
    private int id;
    private String email;
    private String phone;
}
