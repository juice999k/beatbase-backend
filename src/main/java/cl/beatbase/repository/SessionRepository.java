package cl.beatbase.repository;
import cl.beatbase.model.RefreshSession;import java.util.*;import org.springframework.data.jpa.repository.*;import org.springframework.data.repository.query.Param;
public interface SessionRepository extends JpaRepository<RefreshSession,String> {@Lock(jakarta.persistence.LockModeType.PESSIMISTIC_WRITE) @Query("select s from RefreshSession s where s.tokenHash=:hash") Optional<RefreshSession> lockByHash(@Param("hash")String hash);}
