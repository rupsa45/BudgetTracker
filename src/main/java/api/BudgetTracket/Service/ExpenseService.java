
package api.BudgetTracket.Service;

import java.util.List;

import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Service;

import api.BudgetTracket.Entity.Expense;
import api.BudgetTracket.Entity.User;
import api.BudgetTracket.Repository.ExpenseRepository;
import api.BudgetTracket.Repository.UserRepository;

@Service
public class ExpenseService {

  private final ExpenseRepository repository;
  private final UserRepository userRepository;

  public ExpenseService(
      ExpenseRepository repository,
      UserRepository userRepository) {

    this.repository = repository;
    this.userRepository = userRepository;
  }

  // Get the logged-in user's ID
  private String getLoggedInUserId() {

    Authentication authentication = SecurityContextHolder.getContext().getAuthentication();

    String email = authentication.getName();

    User user = userRepository.findByEmail(email)
        .orElseThrow(() -> new IllegalArgumentException("User not found"));

    return user.getId();
  }

  // Add a new expense
  public Expense addExpense(Expense expense) {

    String userId = getLoggedInUserId();

    expense.setUserId(userId);

    return repository.save(expense);
  }

  // Get all expenses of the logged-in user
  public List<Expense> getExpenses() {

    String userId = getLoggedInUserId();

    return repository.findByUserId(userId);
  }

  // Delete an expense belonging to the logged-in user
  public void deleteExpense(String id) {

    String userId = getLoggedInUserId();

    Expense expense = repository.findByIdAndUserId(id, userId)
        .orElseThrow(() -> new IllegalArgumentException("Expense not found"));

    repository.delete(expense);
  }
}
