package medflux.service;

import medflux.model.Consulta;
import medflux.repository.ConsultaRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ConsultaService {

    private final ConsultaRepository repository;

    public ConsultaService(ConsultaRepository repository) {
        this.repository = repository;
    }

    public List<Consulta> listarTodas() {
        return repository.findAll();
    }

    public Consulta salvar(Consulta consulta) {
        return repository.save(consulta);
    }

    public Consulta cancelar(Long id) {

        Consulta consulta = repository.findById(id).orElseThrow();

        consulta.setStatus("Cancelada");

        return repository.save(consulta);
    }
}