package cl.beatbase.model;
import jakarta.persistence.*;import java.math.BigDecimal;import java.time.Instant;import java.util.*;import com.fasterxml.jackson.annotation.JsonIgnore;
@Entity @Table(name="products") public class Product {
 @Id @Column(length=120) public String id;
 @Column(nullable=false,length=100) public String name;
 @Column(length=80) public String tier="";
 @JsonIgnore @ManyToOne(optional=false) @JoinColumn(name="category_id") public Category category;
 @Column(nullable=false,precision=15,scale=2) public BigDecimal price;
 @Column(nullable=false,length=10) public String period="mes";
 @Column(name="request_quota") public Integer requests;
 @Column(nullable=false) public Integer stock=0;
 @Column(nullable=false) public Integer criticalStock=10;
 @Column(length=500) public String description="";
 @Column(length=500) public String image="";
 @ElementCollection(fetch=FetchType.EAGER) @CollectionTable(name="product_features",joinColumns=@JoinColumn(name="product_id")) @OrderColumn(name="feature_order") @Column(name="feature",length=300) public List<String> features=new ArrayList<>();
 @Embedded public Endpoint endpoint=new Endpoint();
 @Column(nullable=false) public boolean active=true;
 public Instant createdAt=Instant.now();public Instant updatedAt=Instant.now();
 @Version @JsonIgnore public Long version;
 public String getCategoryId(){return category==null?null:category.id;}
 @Embeddable public static class Endpoint { @Column(length=10) public String method="GET";@Column(length=300) public String path="/v1/";@Column(length=2000) public String sample="{}"; }
}
