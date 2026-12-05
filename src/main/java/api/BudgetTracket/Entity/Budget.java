package api.BudgetTracket.Entity;

import lombok.Data;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

@Data
@Document(collection = "budgets")
public class Budget {

  @Id
  private String id;

  private String userId;
  private String categoryId;
  private double monthlyLimit;
  private int month;
  private int year;
}