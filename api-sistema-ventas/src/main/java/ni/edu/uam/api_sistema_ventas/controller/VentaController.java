package ni.edu.uam.api_sistema_ventas.controller;

import ni.edu.uam.api_sistema_ventas.model.Perfume;
import ni.edu.uam.api_sistema_ventas.model.Venta;
import ni.edu.uam.api_sistema_ventas.repository.PerfumeRepository;
import ni.edu.uam.api_sistema_ventas.repository.VentaRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/ventas")
public class VentaController {

    @Autowired
    private VentaRepository ventaRepository;

    @Autowired
    private PerfumeRepository perfumeRepository;

    @PostMapping
    public Venta registrarVenta(@RequestBody Venta venta) {

        Perfume perfume = perfumeRepository.findById(venta.getPerfume().getId())
                .orElseThrow(() -> new RuntimeException("Perfume no encontrado"));

        venta.setTotal(perfume.getPrecio() * venta.getCantidad());
        venta.setPerfume(perfume);

        return ventaRepository.save(venta);
    }

    @GetMapping
    public List<Venta> listarVentas() {
        return ventaRepository.findAll();
    }
}