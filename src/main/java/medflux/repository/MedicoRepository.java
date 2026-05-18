package medflux.repository;

import medflux.entity.Medico;
import org.springframework.data.jpa.repository.JpaRepository;

public interface MedicoRepository
        extends JpaRepository<Medico, Long> {
}