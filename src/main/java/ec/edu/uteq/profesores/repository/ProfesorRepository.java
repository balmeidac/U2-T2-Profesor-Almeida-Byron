package ec.edu.uteq.profesores.repository;

import ec.edu.uteq.profesores.model.Profesor;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.List;

@Repository
public interface ProfesorRepository extends JpaRepository<Profesor, Long> {
    boolean existsByCedula(String cedula);
    boolean existsByCedulaAndIdNot(String cedula, Long id);
    List<Profesor> findByApellidosContainingIgnoreCase(String apellidos);
    List<Profesor> findByEspecialidadIgnoreCase(String especialidad);
    List<Profesor> findByEstadoTrue();
}

