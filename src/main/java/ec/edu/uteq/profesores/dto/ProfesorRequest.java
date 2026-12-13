package ec.edu.uteq.profesores.dto;

import jakarta.validation.constraints.*;
import java.time.LocalDate;

public record ProfesorRequest(
        @NotBlank @Pattern(regexp = "[0-9]{10}", message = "La cédula debe tener 10 dígitos") String cedula,
        @NotBlank String nombres,
        @NotBlank String apellidos,
        @NotBlank @Email String correo,
        @NotBlank String especialidad,
        @NotNull @Min(1) @Max(40) Integer horasSemanales,
        @NotNull @PastOrPresent LocalDate fechaContratacion,
        Boolean estado
) {}

