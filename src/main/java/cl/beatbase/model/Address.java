package cl.beatbase.model;
import jakarta.persistence.*;
@Embeddable public class Address {
 @Column(length=300) public String calle="";
 @Column(length=60) public String depto="";
 @Column(length=100) public String region="";
 @Column(length=100) public String comuna="";
}
