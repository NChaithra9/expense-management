package com.example.expense.service;

import com.example.expense.dto.CreateExpenseRequest;
import com.example.expense.dto.ExpenseResponse;
import com.example.expense.dto.UpdateExpenseRequest;
import com.example.expense.entity.Expense;
import com.example.expense.entity.ExpenseStatus;
import com.example.expense.entity.User;
import com.example.expense.exception.ExpNotFound;
import com.example.expense.repository.ExpenseRepository;
import com.example.expense.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import java.time.LocalDateTime;
import java.util.List;
@Service
@RequiredArgsConstructor
public class ExpenseService {
    private final ExpenseRepository expenseRepository;
    private final UserRepository userRepository;
    // Create Expense
    public ExpenseResponse createExpense(CreateExpenseRequest request) {
        User user = userRepository.findById(request.getUserId())
                .orElseThrow(() ->
                        new RuntimeException(
                                "User not found with id: " + request.getUserId()
                        ));
        Expense expense = new Expense();
        expense.setTitle(request.getTitle());
        expense.setDescription(request.getDescription());
        expense.setAmount(request.getAmount());
        expense.setStatus(ExpenseStatus.PENDING);
        expense.setCreatedAt(LocalDateTime.now());
        expense.setUser(user);
        Expense savedExpense = expenseRepository.save(expense);
        return new ExpenseResponse(
                savedExpense.getId(),
                savedExpense.getTitle(),
                savedExpense.getAmount(),
                savedExpense.getDescription(),
                savedExpense.getStatus(),
                savedExpense.getCreatedAt(),
                savedExpense.getUser().getId(),
                savedExpense.getUser().getName()
        );
    }
    // Get All Expenses
    public List<ExpenseResponse> getAllExpenses() {
        List<Expense> expenses = expenseRepository.findAll();
        return expenses.stream()
                .map(expense -> new ExpenseResponse(
                        expense.getId(),
                        expense.getTitle(),
                        expense.getAmount(),
                        expense.getDescription(),
                        expense.getStatus(),
                        expense.getCreatedAt(),
                        expense.getUser().getId(),
                        expense.getUser().getName()
                ))
                .toList();
    }
    // Get Expense By ID
    public ExpenseResponse getExpenseById(Long id) {

        Expense expense = expenseRepository.findById(id)
                .orElseThrow(() ->
                        new ExpNotFound(
                                "Expense not found with id: " + id
                        ));
        return new ExpenseResponse(
                expense.getId(),
                expense.getTitle(),
                expense.getAmount(),
                expense.getDescription(),
                expense.getStatus(),
                expense.getCreatedAt(),
                expense.getUser().getId(),
                expense.getUser().getName()
        );
    }

    // Update Expense
    public ExpenseResponse updateExpense(
            Long id,
            CreateExpenseRequest request) {
        Expense expense = expenseRepository.findById(id)
                .orElseThrow(() ->
                        new ExpNotFound(
                                "Expense not found with id: " + id
                        ));
        // Only PENDING expenses can be updated
        if (expense.getStatus() != ExpenseStatus.PENDING) {
            throw new IllegalStateException(
                    "Only pending expenses can be updated."
            );
        }
        expense.setTitle(request.getTitle());
        expense.setDescription(request.getDescription());
        expense.setAmount(request.getAmount());
        Expense updatedExpense = expenseRepository.save(expense);
        return new ExpenseResponse(
                updatedExpense.getId(),
                updatedExpense.getTitle(),
                updatedExpense.getAmount(),
                updatedExpense.getDescription(),
                updatedExpense.getStatus(),
                updatedExpense.getCreatedAt(),
                updatedExpense.getUser().getId(),
                updatedExpense.getUser().getName()
        );
    }
    public void deleteExpense(Long id) {
        Expense expense = expenseRepository.findById(id)
                .orElseThrow(() ->
                        new ExpNotFound(
                                "Expense not found with id: " + id
                        ));
        expenseRepository.delete(expense);
    }
}