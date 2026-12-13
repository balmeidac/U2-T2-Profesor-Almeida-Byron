package ec.edu.uteq.profesores.component;

import org.springframework.stereotype.Component;

@Component
public class GeneradorCodigo {
    public String generar(Long id) {
        return String.format("PROF-%04d", id);
    }
}
