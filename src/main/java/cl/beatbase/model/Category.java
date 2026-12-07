package cl.beatbase.model;
import jakarta.persistence.*;
@Entity @Table(name="categories") public class Category {
 @Id @Column(length=120) public String id;
 @Column(nullable=false,length=100) public String name;
 @Column(length=500) public String description;
}
