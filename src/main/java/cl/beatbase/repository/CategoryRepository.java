package cl.beatbase.repository;
import cl.beatbase.model.Category;import java.util.*;import org.springframework.data.jpa.repository.*;import org.springframework.data.repository.query.Param;
public interface CategoryRepository extends JpaRepository<Category,String> {}
