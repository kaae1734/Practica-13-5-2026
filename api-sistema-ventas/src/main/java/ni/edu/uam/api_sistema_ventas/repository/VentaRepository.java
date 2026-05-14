package ni.edu.uam.api_sistema_ventas.repository;

import ni.edu.uam.api_sistema_ventas.model.Venta;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface VentaRepository extends JpaRepository<Venta, Long> {
}