package ni.edu.uam.api_sistema_ventas.controller;

import ni.edu.uam.api_sistema_ventas.model.Perfume;
import ni.edu.uam.api_sistema_ventas.repository.PerfumeRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/perfumes")
public class PerfumeController {

    @Autowired
    private PerfumeRepository perfumeRepository;

    @GetMapping
    public List<Perfume> listarPerfumes() {
        return perfumeRepository.findAll();
    }

    @PostMapping
    public Perfume guardarPerfume(@RequestBody Perfume perfume) {
        return perfumeRepository.save(perfume);
    }
}