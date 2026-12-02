package co.com.crediya.jpa;
import co.com.crediya.jpa.Entity.RoleEntity; // <-- IMPORTANTE
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.Optional;
import java.util.UUID;

public interface RoleJPARepository extends JpaRepository<RoleEntity, UUID> {
    Optional<RoleEntity> findByNombre(String nombre);
}