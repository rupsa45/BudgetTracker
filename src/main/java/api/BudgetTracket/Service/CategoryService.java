package api.BudgetTracket.Service;

import java.util.List;

import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Service;

import api.BudgetTracket.Dto.CategoryRequest;
import api.BudgetTracket.Entity.Category;
import api.BudgetTracket.Entity.User;
import api.BudgetTracket.Repository.CategoryRepository;
import api.BudgetTracket.Repository.UserRepository;

@Service
public class CategoryService {

  private final CategoryRepository categoryRepository;
  private final UserRepository userRepository;

  public CategoryService(CategoryRepository categoryRepository, UserRepository userRepository) {
    this.categoryRepository = categoryRepository;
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

  // Create category
  public Category createCategory(CategoryRequest request) {

    String userId = getLoggedInUserId();

    Category category = new Category();

    category.setName(request.name());
    category.setUserId(userId);

    return categoryRepository.save(category);
  }

  // Get all categories of logged-in user
  public List<Category> getAllCategories() {

    String userId = getLoggedInUserId();

    return categoryRepository.findByUserId(userId);
  }

  // Get category by ID
  public Category getCategoryById(String id) {

    String userId = getLoggedInUserId();

    return categoryRepository.findByUserIdAndUsername(id, userId)
        .orElseThrow(() -> new IllegalArgumentException("Category not found"));
  }

  // Update category
  public Category updateCategory(
      String id, CategoryRequest request) {

    String userId = getLoggedInUserId();

    Category category = categoryRepository
        .findByUserIdAndUsername(id, userId)
        .orElseThrow(() -> new IllegalArgumentException("Category not found"));

    category.setName(request.name());

    return categoryRepository.save(category);
  }

  // Delete category
  public void deleteCategory(String id) {

    String userId = getLoggedInUserId();

    Category category = categoryRepository
        .findByUserIdAndUsername(id, userId)
        .orElseThrow(() -> new IllegalArgumentException("Category not found"));

    categoryRepository.delete(category);
  }
}