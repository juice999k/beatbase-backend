package cl.beatbase.model;
import jakarta.persistence.*;import java.math.BigDecimal;import com.fasterxml.jackson.annotation.JsonIgnore;
@Entity @Table(name="order_items") public class OrderItem {
 @Id @GeneratedValue(strategy=GenerationType.IDENTITY) public Long id;
 @JsonIgnore @ManyToOne(optional=false) @JoinColumn(name="order_id") public PurchaseOrder order;
 @Column(nullable=false,length=120) public String productId;
 public String name;@Column(nullable=false,precision=15,scale=2) public BigDecimal price;
 public int quantity;public String period;
}
