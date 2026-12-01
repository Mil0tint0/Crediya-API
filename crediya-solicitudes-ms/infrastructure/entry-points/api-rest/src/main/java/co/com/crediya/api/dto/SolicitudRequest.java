package co.com.crediya.api.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import java.math.BigDecimal;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class SolicitudRequest {
    private String documentoIdentidad;
    private BigDecimal monto;
    private Integer plazoMeses;
    private Long tipoPrestamoId;
}