package co.com.crediya.jpa.Entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import java.math.BigDecimal;
import java.time.LocalDateTime;

@Entity
@Table(name = "solicitudes")
@Getter @Setter @Builder @NoArgsConstructor @AllArgsConstructor
public class SolicitudEntity {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    @Column(name = "documento_identidad") private String documentoIdentidad;
    private BigDecimal monto;
    @Column(name = "plazo_meses") private Integer plazoMeses;
    private String estado;
    @Column(name = "fecha_solicitud") private LocalDateTime fechaSolicitud;
    @Column(name = "tipo_prestamo_id") private Long tipoPrestamoId;
}