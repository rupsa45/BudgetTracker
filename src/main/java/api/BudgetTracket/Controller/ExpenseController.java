package api.BudgetTracket.Controller;

import java.util.List;

import jakarta.validation.Valid;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import api.BudgetTracket.Entity.Expense;
import api.BudgetTracket.Service.ExpenseService;

@RestController
@RequestMapping("/expenses")
public class ExpenseController {

  private final ExpenseService expenseService;

  public ExpenseController(ExpenseService expenseService) {
    this.expenseService = expenseService;
  }

  // Add a new expense
  @PostMapping
  public ResponseEntity<Expense> addExpense(
      @Valid @RequestBody Expense expense) {

    Expense savedExpense = expenseService.addExpense(expense);

    return ResponseEntity.status(HttpStatus.CREATED).body(savedExpense);
  }

  // Get all expenses of the logged-in user
  @GetMapping
  public ResponseEntity<List<Expense>> getExpenses() {

    List<Expense> expenses = expenseService.getExpenses();

    return ResponseEntity.ok(expenses);
  }

  @DeleteMapping("/{id}")
  public ResponseEntity<Void> deleteExpense(@PathVariable String id) {

    expenseService.deleteExpense(id);

    return ResponseEntity.noContent().build();
  }
}
