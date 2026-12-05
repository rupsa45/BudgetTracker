package api.BudgetTracket.Repository;

import org.springframework.data.mongodb.repository.MongoRepository;

import api.BudgetTracket.Entity.Expense;

import java.util.List;

public interface ExpenseRepository
    extends MongoRepository<Expense, String> {

  List<Expense> findByUserId(String userId);

  List<Expense> findByUserIdAndCategoryId(String userId, String categoryId);
}
