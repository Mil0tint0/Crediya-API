package co.com.crediya.jpa;

import co.com.crediya.jpa.Entity.TipoPrestamoEntity;
import org.springframework.data.jpa.repository.JpaRepository;

public interface TipoPrestamoJPARepository extends JpaRepository<TipoPrestamoEntity, Long> {
}