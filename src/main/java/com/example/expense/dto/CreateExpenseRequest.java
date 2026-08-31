package com.example.expense.dto;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class CreateExpenseRequest {
    @NotBlank(message = "Title is required")
    private String title;
    @Positive(message = "Amount must be greater than zero")
    @NotNull(message = "Amount is required")
    private Double amount;
    @NotBlank(message = "Description is required")
    private String description;
    @NotNull(message="User ID is required")
    private Long userId;
}
