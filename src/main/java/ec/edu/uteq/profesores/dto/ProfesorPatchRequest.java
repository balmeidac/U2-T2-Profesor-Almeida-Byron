package ec.edu.uteq.profesores.dto;

import jakarta.validation.constraints.*;
import java.time.LocalDate;

/**
 * Cuerpo del PATCH: todos los campos son opcionales (null = no se modifica).
 * Las anotaciones solo validan los campos que realmente se envían.
 */
public record ProfesorPatchRequest(
        @Pattern(regexp = "[0-9]{10}", message = "La cédula debe tener 10 dígitos") String cedula,
        @Pattern(regexp = ".*\\S.*", message = "No puede estar vacío") String nombres,
        @Pattern(regexp = ".*\\S.*", message = "No puede estar vacío") String apellidos,
        @Email String correo,
        @Pattern(regexp = ".*\\S.*", message = "No puede estar vacío") String especialidad,
        @Min(1) @Max(40) Integer horasSemanales,
        @PastOrPresent LocalDate fechaContratacion,
        Boolean estado
) {}

