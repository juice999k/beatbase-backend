package cl.beatbase.repository;
import cl.beatbase.model.UserAccount;import java.util.*;import org.springframework.data.jpa.repository.*;import org.springframework.data.repository.query.Param;
public interface UserRepository extends JpaRepository<UserAccount,String> {Optional<UserAccount> findByEmailIgnoreCase(String email); boolean existsByEmailIgnoreCase(String email); boolean existsByRun(String run);}
