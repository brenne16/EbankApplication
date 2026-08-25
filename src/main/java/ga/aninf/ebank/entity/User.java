package ga.aninf.ebank.entity;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotNull;

import java.util.*;

@Entity
@Table(name = "users")
public class User extends AbstractAuditEntity {


    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
  private UUID id;
  private String firstname;
  @Column(nullable = false)
  private String lastname;
  @Column(unique = true, nullable = false) @NotNull
  private String email;
  @Column(nullable = false)
  private Boolean enabled = true;

  private String password;

   @ManyToMany(fetch = FetchType.EAGER)
   @JoinTable(name = "users_roles",
                joinColumns = @JoinColumn(name = "user_id"),
                inverseJoinColumns =
                   @JoinColumn(name = "role_id"))
  private List<Role> roles = new ArrayList<>();


    public UUID getId() {
        return id;
    }

    public void setId(UUID id) {
        this.id = id;
    }

    public String getFirstname() {
        return firstname;
    }

    public void setFirstname(String firstname) {
        this.firstname = firstname;
    }

    public String getLastname() {
        return lastname;
    }

    public void setLastname(String lastname) {
        this.lastname = lastname;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public Boolean getEnabled() {
        return enabled;
    }

    public void setEnabled(Boolean enabled) {
        this.enabled = enabled;
    }

    public List<Role> getRoles() {
        return roles;
    }

    public void setRoles(List<Role> roles) {
        this.roles = roles;
    }
    public String getPassword() {
        return password;
    }
    public void setPassword(String password) {
        this.password = password;
    }
}
