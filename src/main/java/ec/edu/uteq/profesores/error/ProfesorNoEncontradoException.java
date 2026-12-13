package ec.edu.uteq.profesores.error;

public class ProfesorNoEncontradoException extends RuntimeException {
    public ProfesorNoEncontradoException() {
        super("Profesor no encontrado");
    }
}

