package medflux.repository;

import medflux.entity.Consulta;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ConsultaRepository
        extends JpaRepository<Consulta, Long> {
}