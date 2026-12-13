package ec.edu.uteq.profesores.controller;

import ec.edu.uteq.profesores.dto.*;
import ec.edu.uteq.profesores.service.ProfesorService;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.net.URI;
import java.util.List;

@RestController
@RequestMapping("/api/profesores")
public class ProfesorController {
    private final ProfesorService service;

    public ProfesorController(ProfesorService service) {
        this.service = service;
    }

    @GetMapping
    public List<ProfesorDTO> listar() { return service.listar(); }

    @GetMapping("/{id}")
    public ProfesorDTO buscar(@PathVariable Long id) {
        return service.buscar(id);
    }

    @PostMapping
    public ResponseEntity<ProfesorDTO> crear(@Valid @RequestBody ProfesorRequest req) {
        ProfesorDTO p = service.crear(req);
        return ResponseEntity.created(URI.create("/api/profesores/" + p.id())).body(p);
    }

    @PutMapping("/{id}")
    public ProfesorDTO actualizar(@PathVariable Long id,
                                  @Valid @RequestBody ProfesorRequest req) {
        return service.actualizar(id, req);
    }

    @PatchMapping("/{id}")
    public ProfesorDTO actualizarParcial(@PathVariable Long id,
                                         @Valid @RequestBody ProfesorPatchRequest req) {
        return service.actualizarParcial(id, req);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> eliminar(@PathVariable Long id) {
        service.eliminar(id);
        return ResponseEntity.noContent().build();
    }

    @GetMapping("/activos")
    public List<ProfesorDTO> activos() { return service.activos(); }

    @GetMapping("/total")
    public long total() { return service.total(); }

    @GetMapping("/buscar")
    public List<ProfesorDTO> buscar(@RequestParam String valor) {
        return service.buscarPorApellido(valor);
    }

    @GetMapping("/filtrar")
    public List<ProfesorDTO> filtrar(@RequestParam String criterio) {
        return service.filtrarPorEspecialidad(criterio);
    }
}

