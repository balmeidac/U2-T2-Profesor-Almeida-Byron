package ec.edu.uteq.profesores.component;

import ec.edu.uteq.profesores.model.Profesor;
import ec.edu.uteq.profesores.repository.ProfesorRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;
import java.time.LocalDate;

/** Registra 10 profesores ficticios al iniciar la aplicación (H2 en memoria). */
@Component
public class CargadorDatos implements CommandLineRunner {
    private final ProfesorRepository repository;

    public CargadorDatos(ProfesorRepository repository) {
        this.repository = repository;
    }

    @Override
    public void run(String... args) {
        if (repository.count() > 0) return;
        repository.save(nuevo("0901000001", "Marco Antonio", "Salazar Vera", "msalazar@example.com", "Programación", 40, LocalDate.of(2015, 3, 2), true));
        repository.save(nuevo("0901000002", "Lucía Fernanda", "Paredes Mora", "lparedes@example.com", "Bases de Datos", 30, LocalDate.of(2018, 9, 10), true));
        repository.save(nuevo("0901000003", "Jorge Luis", "Cedeño Ruiz", "jcedeno@example.com", "Redes", 20, LocalDate.of(2012, 5, 21), true));
        repository.save(nuevo("0901000004", "Andrea Patricia", "Vélez Castro", "avelez@example.com", "Matemáticas", 40, LocalDate.of(2010, 2, 15), true));
        repository.save(nuevo("0901000005", "Carlos Eduardo", "Zambrano Pico", "czambrano@example.com", "Programación", 25, LocalDate.of(2020, 1, 13), true));
        repository.save(nuevo("0901000006", "María José", "Loor Intriago", "mloor@example.com", "Ingeniería de Software", 35, LocalDate.of(2016, 8, 1), true));
        repository.save(nuevo("0901000007", "Pedro Pablo", "Mendoza Alava", "pmendoza@example.com", "Redes", 15, LocalDate.of(2021, 11, 22), false));
        repository.save(nuevo("0901000008", "Sofía Alejandra", "Barre Delgado", "sbarre@example.com", "Bases de Datos", 20, LocalDate.of(2019, 4, 8), true));
        repository.save(nuevo("0901000009", "Diego Armando", "Romero Cevallos", "dromero@example.com", "Matemáticas", 10, LocalDate.of(2023, 7, 17), false));
        repository.save(nuevo("0901000010", "Gabriela Isabel", "Mero Vera", "gmero@example.com", "Ingeniería de Software", 40, LocalDate.of(2014, 6, 30), true));
    }

    private Profesor nuevo(String cedula, String nombres, String apellidos, String correo,
                           String especialidad, int horas, LocalDate fecha, boolean estado) {
        Profesor p = new Profesor();
        p.setCedula(cedula);
        p.setNombres(nombres);
        p.setApellidos(apellidos);
        p.setCorreo(correo);
        p.setEspecialidad(especialidad);
        p.setHorasSemanales(horas);
        p.setFechaContratacion(fecha);
        p.setEstado(estado);
        return p;
    }
}

