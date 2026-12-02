package co.com.crediya.jpa.Mapper;

import co.com.crediya.jpa.Entity.UserEntity;
import co.com.crediya.model.user.User;

public class UserMapper {

    private UserMapper() {}

    public static User toDomain(UserEntity entity) {
        if (entity == null) return null;
        return User.builder()
                .idUsuario(entity.getIdUsuario())
                .nombre(entity.getNombre())
                .apellido(entity.getApellido())
                .fechaNacimiento(entity.getFechaNacimiento())
                .direccion(entity.getDireccion())
                .telefono(entity.getTelefono())
                .correoElectronico(entity.getCorreoElectronico())
                .salarioBase(entity.getSalarioBase())
                .password(entity.getPassword())
                .roleNombre(entity.getRole() != null ? entity.getRole().getNombre() : null)
                .build();
    }

    public static UserEntity toEntity(User domain) {
        if (domain == null) return null;
        return UserEntity.builder()
                .idUsuario(domain.getIdUsuario())
                .nombre(domain.getNombre())
                .apellido(domain.getApellido())
                .fechaNacimiento(domain.getFechaNacimiento())
                .direccion(domain.getDireccion())
                .telefono(domain.getTelefono())
                .correoElectronico(domain.getCorreoElectronico())
                .salarioBase(domain.getSalarioBase())
                .password(domain.getPassword())
                // El rol se asigna en el Adapter
                .build();
    }
}