package api.BudgetTracket.Repository;

import org.springframework.data.mongodb.repository.MongoRepository;

import api.BudgetTracket.Entity.Category;

import java.util.List;
import java.util.Optional;

public interface CategoryRepository extends MongoRepository<Category, String> {

  List<Category> findByUserId(String userId);

  Optional<Category> findByUserIdAndUsername(String userId, String name);
}