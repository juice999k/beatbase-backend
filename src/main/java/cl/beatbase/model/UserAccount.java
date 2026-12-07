package cl.beatbase.model;
import jakarta.persistence.*;import com.fasterxml.jackson.annotation.JsonIgnore;import java.time.LocalDate;
@Entity @Table(name="users",uniqueConstraints={@UniqueConstraint(columnNames="email"),@UniqueConstraint(columnNames="run")}) public class UserAccount {
 @Id @Column(length=120) public String id;
 @Column(nullable=false,length=9) public String run;
 @Column(nullable=false,length=50) public String name;
 @Column(nullable=false,length=100) public String lastName;
 @Column(nullable=false,length=100) public String email;
 @JsonIgnore @Column(nullable=false) public String passwordHash;
 @Column(nullable=false,length=15) public String role="Cliente";
 @Column(nullable=false) public boolean active=true;
 public LocalDate birthDate;
 @Embedded public Address address=new Address();
}
