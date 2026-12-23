package tacos;
<<<<<<< HEAD

=======
>>>>>>> origin/tacocloud-domain
import java.util.Arrays;
import java.util.Collection;

import jakarta.persistence.Entity;
<<<<<<< HEAD
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
=======
import jakarta.persistence.Table;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;

import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.authority.
                                          SimpleGrantedAuthority;
>>>>>>> origin/tacocloud-domain
import org.springframework.security.core.userdetails.UserDetails;

import lombok.AccessLevel;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.RequiredArgsConstructor;

@Entity
<<<<<<< HEAD
@Table(name = "users")
@Data
@NoArgsConstructor(access = AccessLevel.PRIVATE, force = true)
=======
@Data
@Table(name = "users")
@NoArgsConstructor(access=AccessLevel.PRIVATE, force=true)
>>>>>>> origin/tacocloud-domain
@RequiredArgsConstructor
public class User implements UserDetails {

  private static final long serialVersionUID = 1L;

  @Id
<<<<<<< HEAD
  @GeneratedValue(strategy = GenerationType.AUTO)
  private Long id;

  private final String username;
=======
  @GeneratedValue(strategy=GenerationType.AUTO)
  private Long id;
  
  private final String username;
  
>>>>>>> origin/tacocloud-domain
  private final String password;
  private final String fullname;
  private final String street;
  private final String city;
  private final String state;
  private final String zip;
  private final String phoneNumber;
<<<<<<< HEAD

=======
  
>>>>>>> origin/tacocloud-domain
  @Override
  public Collection<? extends GrantedAuthority> getAuthorities() {
    return Arrays.asList(new SimpleGrantedAuthority("ROLE_USER"));
  }

  @Override
<<<<<<< HEAD
  public boolean isAccountNonExpired() { return true; }

  @Override
  public boolean isAccountNonLocked() { return true; }

  @Override
  public boolean isCredentialsNonExpired() { return true; }

  @Override
  public boolean isEnabled() { return true; }
}
=======
  public boolean isAccountNonExpired() {
    return true;
  }

  @Override
  public boolean isAccountNonLocked() {
    return true;
  }

  @Override
  public boolean isCredentialsNonExpired() {
    return true;
  }

  @Override
  public boolean isEnabled() {
    return true;
  }

}
>>>>>>> origin/tacocloud-domain
