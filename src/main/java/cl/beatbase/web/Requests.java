package cl.beatbase.web;
import jakarta.validation.*;import jakarta.validation.constraints.*;import java.math.BigDecimal;import java.time.LocalDate;import java.util.*;import cl.beatbase.model.Product;import cl.beatbase.model.PurchaseOrder;
public class Requests {
 public record Login(@NotBlank @Size(max=100) String email,@NotBlank @Size(min=4,max=10) String password){}
 public record Refresh(@NotBlank String refreshToken){}
 public record AddressInput(@NotBlank @Size(max=300) String calle,@Size(max=60) String depto,@NotBlank @Size(max=100) String region,@NotBlank @Size(max=100) String comuna){}
 public record Register(@NotBlank @Pattern(regexp="[0-9]{6,8}[0-9Kk]",message="RUN sin puntos ni guion, entre 7 y 9 caracteres.") String run,@NotBlank @Size(max=50)String name,@NotBlank @Size(max=100)String lastName,@NotBlank @Size(max=100)String email,@NotBlank @Size(min=4,max=10)String password,LocalDate birthDate,@NotNull @Valid AddressInput address){}
 public record UserInput(@NotBlank String run,@NotBlank @Size(max=50)String name,@NotBlank @Size(max=100)String lastName,@NotBlank @Size(max=100)String email,@Size(min=4,max=10)String password,@NotBlank String role,LocalDate birthDate,@NotNull @Valid AddressInput address){}
 public record ProductInput(@Size(min=3,max=120)String id,@NotBlank @Size(max=100)String name,@Size(max=80)String tier,@NotBlank String categoryId,@NotNull @DecimalMin("0.00") @Digits(integer=13,fraction=2)BigDecimal price,@NotBlank @Pattern(regexp="mes|único")String period,@Min(0)Integer requests,@NotNull @Min(0)Integer stock,@Min(0)Integer criticalStock,@Size(max=500)String description,@Size(max=500)String image,@Size(max=30)List<@NotBlank @Size(max=300)String> features,Product.Endpoint endpoint){}
 public record Item(@NotBlank String productId,@Min(1)@Max(99)int quantity){}
 public record Customer(@NotBlank @Size(max=50)String nombre,@NotBlank @Size(max=100)String apellidos,@NotBlank @Email @Size(max=100)String correo,@NotBlank @Size(max=300)String calle,@Size(max=60)String depto,@NotBlank @Size(max=100)String region,@NotBlank @Size(max=100)String comuna,@Size(max=500)String indicaciones){}
 public record OrderInput(@NotNull @Valid Customer customer,@NotEmpty @Size(max=30)List<@Valid Item> items){}
 public record Contact(@NotBlank @Size(max=100)String nombre,@NotBlank @Size(max=100)String correo,@NotBlank @Size(max=500)String mensaje){}
}
