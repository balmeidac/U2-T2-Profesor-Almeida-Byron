package ec.edu.uteq.profesores.service;

import ec.edu.uteq.profesores.component.GeneradorCodigo;
import ec.edu.uteq.profesores.dto.*;
import ec.edu.uteq.profesores.error.*;
import ec.edu.uteq.profesores.model.Profesor;
import ec.edu.uteq.profesores.repository.ProfesorRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.util.List;

@Service
@Transactional
public class ProfesorService {
    private final ProfesorRepository repository;
    private final GeneradorCodigo generador;

    public ProfesorService(ProfesorRepository repository, GeneradorCodigo generador) {
        this.repository = repository;
        this.generador = generador;
    }

    public List<ProfesorDTO> listar() {
        return repository.findAll().stream().map(this::dto).toList();
    }

    public ProfesorDTO buscar(Long id) {
        return dto(obtener(id));
    }

    // Regla de negocio: cédula única y todo profesor nuevo se registra activo
    public ProfesorDTO crear(ProfesorRequest req) {
        if (repository.existsByCedula(req.cedula()))
            throw new CedulaDuplicadaException();
        Profesor p = new Profesor();
        copiar(p, req);
        p.setEstado(true);
        return dto(repository.save(p));
    }

    // PUT: reemplaza todos los atributos
    public ProfesorDTO actualizar(Long id, ProfesorRequest req) {
        Profesor p = obtener(id);
        if (repository.existsByCedulaAndIdNot(req.cedula(), id))
            throw new CedulaDuplicadaException();
        copiar(p, req);
        if (req.estado() != null) p.setEstado(req.estado());
        return dto(repository.save(p));
    }

    // PATCH: modifica solo los atributos enviados (distintos de null)
    public ProfesorDTO actualizarParcial(Long id, ProfesorPatchRequest req) {
        Profesor p = obtener(id);
        if (req.cedula() != null) {
            if (repository.existsByCedulaAndIdNot(req.cedula(), id))
                throw new CedulaDuplicadaException();
            p.setCedula(req.cedula());
        }
        if (req.nombres() != null) p.setNombres(req.nombres());
        if (req.apellidos() != null) p.setApellidos(req.apellidos());
        if (req.correo() != null) p.setCorreo(req.correo());
        if (req.especialidad() != null) p.setEspecialidad(req.especialidad());
        if (req.horasSemanales() != null) p.setHorasSemanales(req.horasSemanales());
        if (req.fechaContratacion() != null) p.setFechaContratacion(req.fechaContratacion());
        if (req.estado() != null) p.setEstado(req.estado());
        return dto(repository.save(p));
    }

    public void eliminar(Long id) {
        repository.delete(obtener(id));
    }

    public List<ProfesorDTO> activos() {
        return repository.findByEstadoTrue().stream().map(this::dto).toList();
    }

    public long total() {
        return repository.count();
    }

    public List<ProfesorDTO> buscarPorApellido(String valor) {
        return repository.findByApellidosContainingIgnoreCase(valor)
                .stream().map(this::dto).toList();
    }

    public List<ProfesorDTO> filtrarPorEspecialidad(String criterio) {
        return repository.findByEspecialidadIgnoreCase(criterio)
                .stream().map(this::dto).toList();
    }

    private Profesor obtener(Long id) {
        return repository.findById(id).orElseThrow(ProfesorNoEncontradoException::new);
    }

    private void copiar(Profesor p, ProfesorRequest r) {
        p.setCedula(r.cedula());
        p.setNombres(r.nombres());
        p.setApellidos(r.apellidos());
        p.setCorreo(r.correo());
        p.setEspecialidad(r.especialidad());
        p.setHorasSemanales(r.horasSemanales());
        p.setFechaContratacion(r.fechaContratacion());
    }

    private ProfesorDTO dto(Profesor p) {
        return new ProfesorDTO(p.getId(), generador.generar(p.getId()),
                p.getCedula(), p.getNombres(), p.getApellidos(), p.getCorreo(),
                p.getEspecialidad(), p.getHorasSemanales(), p.getFechaContratacion(),
                p.isEstado());
    }
}

