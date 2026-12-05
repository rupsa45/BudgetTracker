package api.BudgetTracket.Service;

import java.util.List;

import org.springframework.stereotype.Service;

import api.BudgetTracket.Entity.Expense;
import api.BudgetTracket.Repository.ExpenseRepository;

@Service
public class ExpenseService {

  private final ExpenseRepository repository;

  public ExpenseService(ExpenseRepository repository) {
    this.repository = repository;
  }

  public Expense addExpense(Expense expense, String userId) {

    expense.setUserId(userId);

    return repository.save(expense);
  }

  public List<Expense> getExpenses(String userId) {

    return repository.findByUserId(userId);
  }

  public void deleteExpense(String id, String userId) {

    Expense expense = repository.findById(id)
        .filter(e -> e.getUserId().equals(userId))
        .orElseThrow(() -> new RuntimeException("Expense not found"));

    repository.delete(expense);
  }
}