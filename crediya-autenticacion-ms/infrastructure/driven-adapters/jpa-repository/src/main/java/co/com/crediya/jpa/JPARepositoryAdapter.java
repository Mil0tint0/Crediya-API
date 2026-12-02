package co.com.crediya.jpa;

import co.com.crediya.jpa.Entity.RoleEntity;
import co.com.crediya.jpa.Entity.UserEntity;
import co.com.crediya.jpa.Mapper.UserMapper;
import co.com.crediya.model.user.User;
import co.com.crediya.model.user.gateways.UserRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Repository;
import org.springframework.transaction.annotation.Transactional;

@Slf4j
@Repository
@RequiredArgsConstructor
public class JPARepositoryAdapter implements UserRepository {

    private final JPARepository jpaRepository;
    private final RoleJPARepository roleRepository;

    @Override
    public boolean existsByCorreo(String correoElectronico) {
        return jpaRepository.existsByCorreoElectronico(correoElectronico);
    }

    @Override
    public User findByCorreo(String correoElectronico) {
        return jpaRepository.findByCorreoElectronico(correoElectronico)
                .map(UserMapper::toDomain)
                .orElse(null);
    }

    @Override
    @Transactional
    public User save(User user) {
        log.info("Guardando usuario con correo: {}", user.getCorreoElectronico());
        UserEntity entity = UserMapper.toEntity(user);

        if (entity.getRole() == null) {
            RoleEntity rolCliente = roleRepository.findByNombre("CLIENTE")
                    .orElseThrow(() -> new RuntimeException("Rol CLIENTE no existe en BD"));
            entity.setRole(rolCliente);
        }

        UserEntity saved = jpaRepository.save(entity);
        return UserMapper.toDomain(saved);
    }
}