package co.com.crediya.api;

import co.com.crediya.api.dto.SolicitudRequest;
import co.com.crediya.api.dto.SolicitudResponse;
import co.com.crediya.model.solicitud.Solicitud;
import co.com.crediya.model.tipoprestamo.TipoPrestamo;
import co.com.crediya.usecase.solicitud.RegistrarSolicitudUseCase;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j; // <-- IMPORTANTE
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@Slf4j // <-- IMPORTANTE
@RestController
@RequestMapping("/api/v1/solicitud")
@RequiredArgsConstructor
public class SolicitudController {
    private final RegistrarSolicitudUseCase useCase;

    @PostMapping
    public ResponseEntity<SolicitudResponse> crearSolicitud(@RequestBody SolicitudRequest request) {
        log.info("POST /api/v1/solicitud - Doc: {}", request.getDocumentoIdentidad());

        Solicitud solicitud = Solicitud.builder()
                .documentoIdentidad(request.getDocumentoIdentidad())
                .monto(request.getMonto())
                .plazoMeses(request.getPlazoMeses())
                .tipoPrestamo(TipoPrestamo.builder().id(request.getTipoPrestamoId()).build())
                .build();

        Solicitud guardada = useCase.registrarSolicitud(solicitud);

        return ResponseEntity.status(HttpStatus.CREATED).body(SolicitudResponse.builder()
                .id(guardada.getId())
                .estado(guardada.getEstado())
                .mensaje("Solicitud registrada exitosamente.")
                .build());
    }
}