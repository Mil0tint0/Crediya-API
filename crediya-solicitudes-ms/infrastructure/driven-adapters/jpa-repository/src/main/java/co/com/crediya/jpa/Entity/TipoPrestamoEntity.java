package co.com.crediya.jpa.Entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import java.math.BigDecimal;

@Entity
@Table(name = "tipos_prestamo")
@Getter @Setter @Builder @NoArgsConstructor @AllArgsConstructor
public class TipoPrestamoEntity {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String nombre;
    @Column(name = "tasa_interes") private BigDecimal tasaInteres;
}