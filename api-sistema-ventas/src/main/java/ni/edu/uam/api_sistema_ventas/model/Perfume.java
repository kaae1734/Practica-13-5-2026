package ni.edu.uam.api_sistema_ventas.model;

import jakarta.persistence.*;
import lombok.Data;

@Entity
@Table(name = "perfumes")
@Data
public class Perfume {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String nombre;
    private String marca; // Ejemplo: KAAE
    private String fragancia; // Ejemplo: Cítrico, Amaderado
    private Double precio;
    private Integer stock;
}