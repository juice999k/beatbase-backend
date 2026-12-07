package cl.beatbase.model;
import jakarta.persistence.*;import java.math.BigDecimal;import java.time.Instant;import java.util.*;
@Entity @Table(name="purchase_orders") public class PurchaseOrder {
 @Id @Column(length=120) public String id;
 @Column(nullable=false,unique=true) public String number;
 @Column(nullable=false,length=120) public String userId;
 @Embedded public Customer customer;
 @OneToMany(mappedBy="order",cascade=CascadeType.ALL,fetch=FetchType.EAGER) public List<OrderItem> items=new ArrayList<>();
 @Column(nullable=false,precision=17,scale=2) public BigDecimal total;
 public String apiKey;public String status="Pagada demo";public Instant createdAt=Instant.now();
 @Embeddable public static class Customer {public String nombre;public String apellidos;public String correo;public String calle;public String depto;public String region;public String comuna;@Column(length=500)public String indicaciones;}
}
