package com.example.expense.dto;
import com.example.expense.entity.UserRole;
import lombok.AllArgsConstructor;
import lombok.Getter;
@Getter
@AllArgsConstructor
public class UserResponse {
    private Long id;
    private String name;
    private String email;
    private UserRole role;
}
//no password because we don't want to expose it in the response
