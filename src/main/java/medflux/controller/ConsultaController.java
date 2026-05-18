package medflux.controller;

import medflux.model.Consulta;
import medflux.service.ConsultaService;

import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/consultas")
@CrossOrigin("*")

public class ConsultaController {

    private final ConsultaService service;

    public ConsultaController(ConsultaService service) {
        this.service = service;
    }

    @GetMapping
    public List<Consulta> listar() {
        return service.listarTodas();
    }

    @PostMapping
    public Consulta agendar(@RequestBody Consulta consulta) {
        return service.salvar(consulta);
    }

    @PutMapping("/{id}/cancelar")
    public Consulta cancelar(@PathVariable Long id) {
        return service.cancelar(id);
    }
}