package ec.edu.uteq.profesores.error;

import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.http.ResponseEntity;
import org.springframework.http.converter.HttpMessageNotReadableException;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.MissingServletRequestParameterException;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.method.annotation.MethodArgumentTypeMismatchException;
import java.util.LinkedHashMap;
import java.util.Map;

@RestControllerAdvice
public class ManejadorExcepciones {

    @ExceptionHandler(ProfesorNoEncontradoException.class)
    public ResponseEntity<Map<String, String>> noEncontrado(ProfesorNoEncontradoException ex) {
        return ResponseEntity.status(404).body(Map.of("mensaje", ex.getMessage()));
    }

    @ExceptionHandler({CedulaDuplicadaException.class, DataIntegrityViolationException.class})
    public ResponseEntity<Map<String, String>> conflicto() {
        return ResponseEntity.status(409).body(Map.of("mensaje", "Conflicto de datos: la cédula ya está registrada"));
    }

    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ResponseEntity<Map<String, Object>> validacion(MethodArgumentNotValidException ex) {
        Map<String, String> errores = new LinkedHashMap<>();
        ex.getBindingResult().getFieldErrors()
                .forEach(e -> errores.put(e.getField(), e.getDefaultMessage()));
        Map<String, Object> cuerpo = new LinkedHashMap<>();
        cuerpo.put("mensaje", "Datos inválidos");
        cuerpo.put("errores", errores);
        return ResponseEntity.badRequest().body(cuerpo);
    }

    @ExceptionHandler({HttpMessageNotReadableException.class,
            MethodArgumentTypeMismatchException.class,
            MissingServletRequestParameterException.class})
    public ResponseEntity<Map<String, String>> peticionIncorrecta() {
        return ResponseEntity.badRequest().body(Map.of("mensaje",
                "Petición incorrecta: revise el formato del JSON, las fechas (aaaa-mm-dd) o los parámetros"));
    }
}

