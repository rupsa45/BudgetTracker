package api.BudgetTracket.Controller;

import java.util.List;

import jakarta.validation.Valid;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import api.BudgetTracket.Dto.CategoryRequest;
import api.BudgetTracket.Entity.Category;
import api.BudgetTracket.Service.CategoryService;

@RestController
@RequestMapping("/categories")
public class CategoryController {

  private final CategoryService categoryService;

  public CategoryController(CategoryService categoryService) {
    this.categoryService = categoryService;
  }

  // Create a new category
  @PostMapping
  public ResponseEntity<Category> createCategory(@Valid @RequestBody CategoryRequest request) {

    Category category = categoryService.createCategory(request);

    return ResponseEntity.status(HttpStatus.CREATED).body(category);
  }

  // Get all categories of the logged-in user
  @GetMapping
  public ResponseEntity<List<Category>> getAllCategories() {

    List<Category> categories = categoryService.getAllCategories();

    return ResponseEntity.ok(categories);
  }

  // Get a category by ID
  @GetMapping("/{id}")
  public ResponseEntity<Category> getCategoryById(
      @PathVariable String id) {

    Category category = categoryService.getCategoryById(id);

    return ResponseEntity.ok(category);
  }

  // Update a category
  @PutMapping("/{id}")
  public ResponseEntity<Category> updateCategory(
      @PathVariable String id,
      @Valid @RequestBody CategoryRequest request) {

    Category updatedCategory = categoryService.updateCategory(id, request);

    return ResponseEntity.ok(updatedCategory);
  }

  // Delete a category
  @DeleteMapping("/{id}")
  public ResponseEntity<Void> deleteCategory(
      @PathVariable String id) {

    categoryService.deleteCategory(id);

    return ResponseEntity.noContent().build();
  }
}
