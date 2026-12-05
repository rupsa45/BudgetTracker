package api.BudgetTracket.Repository;

import org.springframework.data.mongodb.repository.MongoRepository;

import api.BudgetTracket.Entity.Budget;

import java.util.List;
import java.util.Optional;

public interface BudgetRepository extends MongoRepository<Budget, String> {

  List<Budget> findByUserId(String userId);

  Optional<Budget> findByUserIdAndCategoryIdAndMonthAndYear(
      String userId,
      String categoryId,
      int month,
      int year);
}
