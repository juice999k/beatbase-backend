package cl.beatbase.repository;
import cl.beatbase.model.ContactMessage;import java.util.*;import org.springframework.data.jpa.repository.*;import org.springframework.data.repository.query.Param;
public interface ContactRepository extends JpaRepository<ContactMessage,String> {}
