package com.example.expense.entity;
import java.time.LocalDateTime;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
@Entity
@Table(name="expenses")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor 
public class Expense {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String title;
    private Double amount;
    private String description;
    @Enumerated(EnumType.STRING)
    private ExpenseStatus status;
    private LocalDateTime createdAt;
    @ManyToOne
    @JoinColumn(name="user_id",nullable=false)
    private User user;
}
