package cl.beatbase.model;
import jakarta.persistence.*;import java.time.Instant;
@Entity @Table(name="refresh_sessions") public class RefreshSession {
 @Id public String id;
 @Column(nullable=false,length=120) public String userId;
 @Column(nullable=false,unique=true,length=64) public String tokenHash;
 public Instant expiresAt;public boolean revoked=false;
}
