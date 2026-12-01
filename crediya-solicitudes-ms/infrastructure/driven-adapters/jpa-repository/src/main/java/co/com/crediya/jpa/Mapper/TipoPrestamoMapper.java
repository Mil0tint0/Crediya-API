package co.com.crediya.jpa.Mapper;

import co.com.crediya.jpa.Entity.TipoPrestamoEntity;
import co.com.crediya.model.tipoprestamo.TipoPrestamo;

public class TipoPrestamoMapper {

    private TipoPrestamoMapper() {}

    public static TipoPrestamo toDomain(TipoPrestamoEntity entity) {
        if (entity == null) return null;
        return TipoPrestamo.builder()
                .id(entity.getId())
                .nombre(entity.getNombre())
                .tasaInteres(entity.getTasaInteres()) // Asegúrate que en la entidad se llame así
                .build();
    }
}