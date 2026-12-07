package cl.beatbase.repository;
import cl.beatbase.model.PurchaseOrder;import java.util.*;import org.springframework.data.jpa.repository.*;import org.springframework.data.repository.query.Param;
public interface OrderRepository extends JpaRepository<PurchaseOrder,String> {List<PurchaseOrder> findByUserIdOrderByCreatedAtDesc(String userId);List<PurchaseOrder> findAllByOrderByCreatedAtAsc();}
