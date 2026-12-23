package tacos;
<<<<<<< HEAD

import java.io.Serializable;
import java.math.BigDecimal;
=======
import java.io.Serializable;
>>>>>>> origin/tacocloud-domain
import java.util.ArrayList;
import java.util.Date;
import java.util.List;

<<<<<<< HEAD
import jakarta.persistence.CascadeType;
=======
>>>>>>> origin/tacocloud-domain
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
<<<<<<< HEAD
import jakarta.persistence.ManyToOne;
import jakarta.persistence.OneToMany;
=======
import jakarta.persistence.ManyToMany;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.PrePersist;
import jakarta.persistence.Table;
>>>>>>> origin/tacocloud-domain
import jakarta.validation.constraints.Digits;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;

import org.hibernate.validator.constraints.CreditCardNumber;

import lombok.Data;

@Data
@Entity
<<<<<<< HEAD
=======
@Table(name="Taco_Order")
>>>>>>> origin/tacocloud-domain
public class TacoOrder implements Serializable {

  private static final long serialVersionUID = 1L;

  @Id
<<<<<<< HEAD
  @GeneratedValue(strategy = GenerationType.AUTO)
  private Long id;

  private Date placedAt = new Date();
  
=======
  @GeneratedValue(strategy=GenerationType.AUTO)
  private Long id;

  private Date placedAt;

>>>>>>> origin/tacocloud-domain
  @ManyToOne
  private User user;

  @NotBlank(message="Delivery name is required")
  private String deliveryName;

  @NotBlank(message="Street is required")
  private String deliveryStreet;

  @NotBlank(message="City is required")
  private String deliveryCity;

  @NotBlank(message="State is required")
  private String deliveryState;

  @NotBlank(message="Zip code is required")
  private String deliveryZip;

  @CreditCardNumber(message="Not a valid credit card number")
  private String ccNumber;

  @Pattern(regexp="^(0[1-9]|1[0-2])([\\/])([2-9][0-9])$",
           message="Must be formatted MM/YY")
  private String ccExpiration;

  @Digits(integer=3, fraction=0, message="Invalid CVV")
  private String ccCVV;

<<<<<<< HEAD
  @OneToMany(cascade = CascadeType.ALL)
  private List<Taco> tacos = new ArrayList<>();

  public void addTaco(Taco taco) {
    this.tacos.add(taco);
  }

  public BigDecimal getTotalPrice() {
    BigDecimal total = BigDecimal.ZERO;
    for (Taco taco : tacos) {
      total = total.add(taco.getPrice());
    }
    return total;
  }

  public void removeTaco(int index) {
  if (index >= 0 && index < this.tacos.size()) {
    this.tacos.remove(index);
  }
}
=======
  @ManyToMany(targetEntity=Taco.class)
  private List<Taco> tacos = new ArrayList<>();

  public void addTaco(Taco design) {
    this.tacos.add(design);
  }

  @PrePersist
  void placedAt() {
    this.placedAt = new Date();
  }

>>>>>>> origin/tacocloud-domain
}
