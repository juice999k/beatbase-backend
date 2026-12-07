package cl.beatbase.repository;
import cl.beatbase.model.Product;import java.util.*;import org.springframework.data.jpa.repository.*;import org.springframework.data.repository.query.Param;
public interface ProductRepository extends JpaRepository<Product,String> {List<Product> findByActiveTrueOrderByNameAsc(); @Lock(jakarta.persistence.LockModeType.PESSIMISTIC_WRITE) @Query("select p from Product p where p.id=:id") Optional<Product> lockById(@Param("id")String id);}
