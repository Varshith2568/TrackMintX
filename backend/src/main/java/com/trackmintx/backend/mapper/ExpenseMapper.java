package com.trackmintx.backend.mapper;

import com.trackmintx.backend.dto.ExpenseRequestDTO;
import com.trackmintx.backend.dto.ExpenseResponseDTO;
import com.trackmintx.backend.entity.Expense;

public class ExpenseMapper {

    public static Expense toEntity(ExpenseRequestDTO dto) {

        Expense expense = new Expense();

        expense.setDescription(dto.getDescription());
        expense.setAmount(dto.getAmount());
        expense.setCategory(dto.getCategory());
        expense.setDate(dto.getDate());

        return expense;
    }

    public static ExpenseResponseDTO toResponseDTO(Expense expense) {

        ExpenseResponseDTO dto = new ExpenseResponseDTO();

        dto.setId(expense.getId());
        dto.setDescription(expense.getDescription());
        dto.setAmount(expense.getAmount());
        dto.setCategory(expense.getCategory());
        dto.setDate(expense.getDate());

        return dto;
    }

}