package api.BudgetTracket.Repository;

import java.util.List;
import java.util.Optional;

import org.springframework.data.mongodb.repository.MongoRepository;

import api.BudgetTracket.Entity.Expense;

public interface ExpenseRepository extends MongoRepository<Expense, String> {

  List<Expense> findByUserId(String userId);

  Optional<Expense> findByIdAndUserId(String id, String userId);
}