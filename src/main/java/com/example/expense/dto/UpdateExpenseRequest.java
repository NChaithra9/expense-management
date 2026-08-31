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
public class UpdateExpenseRequest {
    @NotBlank(message="Title is required")
    private String title;
    @NotNull(message="Amount is required")
    @Positive(message="Amount shoud be greater than zero")
    private Double amount;
    @NotBlank(message="Description is required")
    private String description;
}
