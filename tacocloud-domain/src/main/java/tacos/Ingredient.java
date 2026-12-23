package tacos;

<<<<<<< HEAD
import java.math.BigDecimal;
=======
>>>>>>> origin/tacocloud-domain
import jakarta.persistence.Entity;
import jakarta.persistence.Id;

import lombok.AccessLevel;
<<<<<<< HEAD
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Entity
@AllArgsConstructor
@NoArgsConstructor(access=AccessLevel.PRIVATE, force=true)
public class Ingredient {

  @Id
  private String id;
  private String name;
  private Type type;
  private BigDecimal price;

  public enum Type {
    WRAP, PROTEIN, VEGGIES, CHEESE, SAUCE, DRINK
=======
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.RequiredArgsConstructor;

@Data
@RequiredArgsConstructor
@NoArgsConstructor(access=AccessLevel.PRIVATE, force=true)
@Entity
public class Ingredient {

  @Id
  private final String id;
  private final String name;
  private final Type type;

  public enum Type {
    WRAP, PROTEIN, VEGGIES, CHEESE, SAUCE
>>>>>>> origin/tacocloud-domain
  }

}
