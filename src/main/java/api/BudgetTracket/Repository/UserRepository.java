package api.BudgetTracket.Repository;

import java.util.Optional;

import org.springframework.data.mongodb.repository.MongoRepository;

import api.BudgetTracket.Entity.User;

public interface UserRepository extends MongoRepository<User, String> {
  Optional<User> findByEmail(String email);

  boolean existsByEmail(String email);
}