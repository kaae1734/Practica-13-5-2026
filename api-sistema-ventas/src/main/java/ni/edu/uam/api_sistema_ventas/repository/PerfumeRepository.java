package ni.edu.uam.api_sistema_ventas.repository;

import ni.edu.uam.api_sistema_ventas.model.Perfume;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface PerfumeRepository extends JpaRepository<Perfume, Long> {
    // Hereda métodos como .save(), .findAll(), .findById() y .deleteById()
}