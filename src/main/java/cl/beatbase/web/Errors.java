package cl.beatbase.web;
import java.util.*;import org.springframework.http.*;import org.springframework.web.bind.annotation.*;import org.springframework.web.bind.MethodArgumentNotValidException;import org.springframework.dao.DataIntegrityViolationException;import org.springframework.http.converter.HttpMessageNotReadableException;
@RestControllerAdvice public class Errors {
 @ExceptionHandler(org.springframework.security.access.AccessDeniedException.class) public ResponseEntity<?> denied(){return ResponseEntity.status(403).body(Map.of("message","No tienes permisos para esta operación."));}
 @ExceptionHandler(ApiException.class) public ResponseEntity<?> api(ApiException e){return ResponseEntity.status(e.status).body(Map.of("message",e.getMessage()));}
 @ExceptionHandler(MethodArgumentNotValidException.class) public ResponseEntity<?> invalid(MethodArgumentNotValidException e){Map<String,String> fields=new LinkedHashMap<>();e.getBindingResult().getFieldErrors().forEach(x->fields.putIfAbsent(x.getField(),x.getDefaultMessage()));return ResponseEntity.badRequest().body(Map.of("message",fields.values().stream().findFirst().orElse("Datos inválidos."),"fields",fields));}
 @ExceptionHandler(HttpMessageNotReadableException.class) public ResponseEntity<?> malformed(){return ResponseEntity.badRequest().body(Map.of("message","El cuerpo JSON no es válido."));}
 @ExceptionHandler(DataIntegrityViolationException.class) public ResponseEntity<?> conflict(){return ResponseEntity.status(409).body(Map.of("message","El correo, RUN o código ya existe, o hay una referencia inválida."));}
 @ExceptionHandler(Exception.class) public ResponseEntity<?> unexpected(Exception e){org.slf4j.LoggerFactory.getLogger(Errors.class).error("Error de operación",e);return ResponseEntity.internalServerError().body(Map.of("message","No fue posible completar la operación. Revisa el servidor."));}
}
