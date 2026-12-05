package api.BudgetTracket.Controller;

import java.util.List;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import api.BudgetTracket.Entity.Expense;
import api.BudgetTracket.Service.ExpenseService;

@RestController
@RequestMapping("/expenses")
public class ExpenseController {

  private final ExpenseService service;

  public ExpenseController(ExpenseService service) {
    this.service = service;
  }

  @PostMapping
  public Expense addExpense(@RequestBody Expense expense) {

    // Replace with authenticated user's ID
    String userId = "USER_ID";

    return service.addExpense(expense, userId);
  }

  @GetMapping
  public List<Expense> getExpenses() {

    String userId = "USER_ID";

    return service.getExpenses(userId);
  }
}