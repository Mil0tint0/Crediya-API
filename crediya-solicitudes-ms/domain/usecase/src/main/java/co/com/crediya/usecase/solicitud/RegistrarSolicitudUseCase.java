package co.com.crediya.usecase.solicitud;

import co.com.crediya.model.exceptions.BusinessException;
import co.com.crediya.model.exceptions.ResourceNotFoundException;
import co.com.crediya.model.solicitud.Solicitud;
import co.com.crediya.model.solicitud.gateways.SolicitudRepository;
import co.com.crediya.model.tipoprestamo.TipoPrestamo;
import co.com.crediya.model.tipoprestamo.gateways.TipoPrestamoRepository;
import lombok.RequiredArgsConstructor;
import java.math.BigDecimal;
import java.time.LocalDateTime;

@RequiredArgsConstructor
public class RegistrarSolicitudUseCase {

    private final SolicitudRepository solicitudRepository;
    private final TipoPrestamoRepository tipoPrestamoRepository;

    public Solicitud registrarSolicitud(Solicitud solicitud) {
        validarDatos(solicitud);

        TipoPrestamo tipoPrestamo = tipoPrestamoRepository.findById(solicitud.getTipoPrestamo().getId());
        if (tipoPrestamo == null) {
            throw new ResourceNotFoundException("El tipo de préstamo no existe.");
        }

        solicitud.setTipoPrestamo(tipoPrestamo);
        solicitud.setEstado("Pendiente de revisión"); // Regla de negocio
        solicitud.setFechaSolicitud(LocalDateTime.now());

        return solicitudRepository.save(solicitud);
    }

    private void validarDatos(Solicitud solicitud) {
        if (solicitud.getDocumentoIdentidad() == null || solicitud.getDocumentoIdentidad().isBlank())
            throw new BusinessException("El documento de identidad es obligatorio.");
        if (solicitud.getMonto() == null || solicitud.getMonto().compareTo(BigDecimal.ZERO) <= 0)
            throw new BusinessException("El monto debe ser mayor a cero.");
        if (solicitud.getPlazoMeses() == null || solicitud.getPlazoMeses() <= 0)
            throw new BusinessException("El plazo debe ser mayor a cero.");
        if (solicitud.getTipoPrestamo() == null || solicitud.getTipoPrestamo().getId() == null)
            throw new BusinessException("El tipo de préstamo es obligatorio.");
    }
}