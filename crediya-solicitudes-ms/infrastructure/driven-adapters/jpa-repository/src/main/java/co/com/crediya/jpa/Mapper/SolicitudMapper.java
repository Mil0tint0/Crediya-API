package co.com.crediya.jpa.Mapper;

import co.com.crediya.jpa.Entity.SolicitudEntity;
import co.com.crediya.model.solicitud.Solicitud;
import co.com.crediya.model.tipoprestamo.TipoPrestamo;

public class SolicitudMapper {

    // De Dominio a Entidad (Para guardar en BD)
    public static SolicitudEntity toEntity(Solicitud domain) {
        if (domain == null) return null;

        return SolicitudEntity.builder()
                .id(domain.getId())
                .documentoIdentidad(domain.getDocumentoIdentidad())
                .monto(domain.getMonto())
                .plazoMeses(domain.getPlazoMeses())
                .estado(domain.getEstado())
                .fechaSolicitud(domain.getFechaSolicitud())
                // Ojo aquí: Extraemos el ID del objeto TipoPrestamo para guardarlo en la columna tipo_prestamo_id
                .tipoPrestamoId(domain.getTipoPrestamo() != null ? domain.getTipoPrestamo().getId() : null)
                .build();
    }

    // De Entidad a Dominio (Para devolver al Controlador)
    public static Solicitud toDomain(SolicitudEntity entity) {
        if (entity == null) return null;

        return Solicitud.builder()
                .id(entity.getId())
                .documentoIdentidad(entity.getDocumentoIdentidad())
                .monto(entity.getMonto())
                .plazoMeses(entity.getPlazoMeses())
                .estado(entity.getEstado())
                .fechaSolicitud(entity.getFechaSolicitud())
                // Reconstruimos un objeto TipoPrestamo básico con el ID de la BD
                .tipoPrestamo(TipoPrestamo.builder().id(entity.getTipoPrestamoId()).build())
                .build();
    }
}