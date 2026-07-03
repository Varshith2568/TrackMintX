package com.trackmintx.backend.service;

import com.trackmintx.backend.dto.ExpenseRequestDTO;
import com.trackmintx.backend.dto.ExpenseResponseDTO;
import com.trackmintx.backend.entity.Expense;
import com.trackmintx.backend.enums.Category;
import com.trackmintx.backend.exception.ExpenseNotFoundException;
import com.trackmintx.backend.mapper.ExpenseMapper;
import com.trackmintx.backend.repository.ExpenseRepository;
import org.springframework.stereotype.Service;
import com.trackmintx.backend.dto.DashboardResponseDTO;

import java.util.List;

@Service
public class ExpenseService {

    private final ExpenseRepository expenseRepository;

    public ExpenseService(ExpenseRepository expenseRepository){
        this.expenseRepository=expenseRepository;
    }

    public ExpenseResponseDTO addExpense(ExpenseRequestDTO request){



        Expense expense = ExpenseMapper.toEntity(request);

        Expense savedExpense = expenseRepository.save(expense);

        return ExpenseMapper.toResponseDTO(savedExpense);
    }

    public List<ExpenseResponseDTO> getAllExpenses() {

        return expenseRepository.findAll()
                .stream()
                .map(ExpenseMapper::toResponseDTO)
                .toList();

    }

    public Expense updateExpense(Long id,Expense updatedExpense){

        Expense expense = expenseRepository.findById(id)
                .orElseThrow(() ->
                        new ExpenseNotFoundException("Expense not found"));
                expense.setDescription(updatedExpense.getDescription());
                expense.setAmount(updatedExpense.getAmount());
                expense.setCategory(updatedExpense.getCategory());
                expense.setDate(updatedExpense.getDate());

                return expenseRepository.save(expense);
    }

    public void deleteExpense(Long id){

        if(!expenseRepository.existsById(id)){
            throw new ExpenseNotFoundException("Expense not found");
        }

        expenseRepository.deleteById(id);
    }

    public List<ExpenseResponseDTO> searchExpenses(String keyword){

        return expenseRepository
                .findByDescriptionContainingIgnoreCase(keyword)
                .stream()
                .map(ExpenseMapper::toResponseDTO)
                .toList();

    }

    public List<ExpenseResponseDTO> getExpensesByCategory(Category category) {

        return expenseRepository.findByCategory(category)
                .stream()
                .map(ExpenseMapper::toResponseDTO)
                .toList();
    }

    public DashboardResponseDTO getDashboard() {

        DashboardResponseDTO dashboard = new DashboardResponseDTO();

        dashboard.setTotalExpenses(expenseRepository.getTotalExpenses());
        dashboard.setTotalTransactions(expenseRepository.getTotalTransactions());
        dashboard.setHighestExpense(expenseRepository.getHighestExpense());
        dashboard.setLowestExpense(expenseRepository.getLowestExpense());
        dashboard.setAverageExpense(expenseRepository.getAverageExpense());

        return dashboard;
    }




}
