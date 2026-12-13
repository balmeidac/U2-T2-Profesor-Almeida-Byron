package ec.edu.uteq.profesores.error;

public class CedulaDuplicadaException extends RuntimeException {
    public CedulaDuplicadaException() { super("Cédula duplicada"); }
}
