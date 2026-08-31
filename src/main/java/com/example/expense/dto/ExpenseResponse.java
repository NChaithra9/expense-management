package com.example.expense.dto;
import com.example.expense.entity.ExpenseStatus;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import java.time.LocalDateTime;
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class ExpenseResponse {
    private Long id;
    private String title;
    private Double amount;
    private String description;
    private ExpenseStatus status;
    private LocalDateTime createdAt;
    private Long userId;
    private String userName;
}