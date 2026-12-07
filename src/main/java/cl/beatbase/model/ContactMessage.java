package cl.beatbase.model;
import jakarta.persistence.*;import java.time.Instant;
@Entity @Table(name="contact_messages") public class ContactMessage {
 @Id public String id;
 @Column(nullable=false,length=100) public String nombre;
 @Column(nullable=false,length=100) public String correo;
 @Column(nullable=false,length=500) public String mensaje;
 public Instant createdAt=Instant.now();
}
