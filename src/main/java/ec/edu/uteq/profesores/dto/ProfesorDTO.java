package ec.edu.uteq.profesores.dto;

import java.time.LocalDate;

public record ProfesorDTO(
        Long id,
        String codigo,
        String cedula,
        String nombres,
        String apellidos,
        String correo,
        String especialidad,
        Integer horasSemanales,
        LocalDate fechaContratacion,
        boolean estado
) {}

