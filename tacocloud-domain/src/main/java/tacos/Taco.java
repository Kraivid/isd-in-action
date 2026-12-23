package tacos;
<<<<<<< HEAD

import java.math.BigDecimal;
=======
>>>>>>> origin/tacocloud-domain
import java.util.ArrayList;
import java.util.Date;
import java.util.List;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.ManyToMany;
<<<<<<< HEAD
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

=======
import jakarta.persistence.PrePersist;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

import org.springframework.data.rest.core.annotation.RestResource;

>>>>>>> origin/tacocloud-domain
import lombok.Data;

@Data
@Entity
<<<<<<< HEAD
public class Taco {

  @Id
  @GeneratedValue(strategy = GenerationType.AUTO)
  private Long id;

  @NotNull
  @Size(min=5, message="Name must be at least 5 characters long")
  private String name;

  private Date createdAt = new Date();

  @Size(min=1, message="You must choose at least 1 ingredient")
  @ManyToMany()
  private List<Ingredient> ingredients = new ArrayList<>();
=======
@RestResource(rel="tacos", path="tacos")
public class Taco {

  @Id
  @GeneratedValue(strategy=GenerationType.AUTO)
  private Long id;
  
  @NotNull
  @Size(min=5, message="Name must be at least 5 characters long")
  private String name;
  
  private Date createdAt;

  @ManyToMany(targetEntity=Ingredient.class)
  @Size(min=1, message="You must choose at least 1 ingredient")
  private List<Ingredient> ingredients = new ArrayList<>();

  @PrePersist
  void createdAt() {
    this.createdAt = new Date();
  }
>>>>>>> origin/tacocloud-domain
  
  public void addIngredient(Ingredient ingredient) {
    this.ingredients.add(ingredient);
  }
<<<<<<< HEAD

  public BigDecimal getPrice() {
    BigDecimal total = BigDecimal.ZERO;
    if (ingredients != null) {
      for (Ingredient ingredient : ingredients) {
        total = total.add(ingredient.getPrice());
      }
    }
    return total;
  }
=======
>>>>>>> origin/tacocloud-domain
}
