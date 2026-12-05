package api.BudgetTracket.Entity;

import lombok.Data;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

import java.time.LocalDate;

@Data
@Document(collection = "expenses")
public class Expense {

  @Id
  private String id;

  private String title;
  private double amount;
  private String description;
  private String categoryId;
  private String userId;
  private LocalDate expenseDate;
}
