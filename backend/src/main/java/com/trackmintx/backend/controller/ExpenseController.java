package com.trackmintx.backend.controller;

import com.trackmintx.backend.dto.DashboardResponseDTO;
import com.trackmintx.backend.dto.ExpenseRequestDTO;
import com.trackmintx.backend.dto.ExpenseResponseDTO;
import com.trackmintx.backend.entity.Expense;
import com.trackmintx.backend.enums.Category;
import com.trackmintx.backend.service.ExpenseService;
import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/expenses")
public class ExpenseController {

    public final ExpenseService expenseService;

    public ExpenseController(ExpenseService expenseService){
        this.expenseService=expenseService;
    }

    @PostMapping
    public ExpenseResponseDTO addExpense(
            @Valid @RequestBody ExpenseRequestDTO request){

        return expenseService.addExpense(request);

    }

    @GetMapping
    public List<ExpenseResponseDTO> getAllExpenses(){
        return expenseService.getAllExpenses();
    }

    @PutMapping("/{id}")
    public Expense updateExpense(@PathVariable Long id,@RequestBody Expense expense){
        return expenseService.updateExpense(id, expense);
    }

    @DeleteMapping("/{id}")
    public String deleteExpense(@PathVariable Long id){
        expenseService.deleteExpense(id);

        return "Expense deleted Sucessfully";
    }

    @GetMapping("/search")
    public List<ExpenseResponseDTO> searchExpenses(
            @RequestParam String keyword){

        return expenseService.searchExpenses(keyword);

    }

    @GetMapping("/category/{category}")
    public List<ExpenseResponseDTO> getExpensesByCategory(
            @PathVariable Category category) {

        return expenseService.getExpensesByCategory(category);
    }

    @GetMapping("/dashboard")
    public DashboardResponseDTO getDashboard() {
        return expenseService.getDashboard();
    }




}
