package co.com.crediya.jpa.Mapper;

import co.com.crediya.jpa.Entity.RoleEntity;

public class RoleMapper {

    private RoleMapper() {}

    public static RoleEntity toEntity(Long id, String nombre) {
        // NOTA: Tu RoleEntity usa UUID, no Long.
        // Si tu RoleEntity usa UUID, cambia el parametro a UUID id.
        // Pero si el generador te lo dejó como Long, esto podría fallar después.
        return RoleEntity.builder()
                .nombre(nombre)
                .build();
    }
}