package co.com.crediya.jpa;

import co.com.crediya.jpa.Entity.SolicitudEntity;
import org.springframework.data.jpa.repository.JpaRepository;

public interface SolicitudJPARepository extends JpaRepository<SolicitudEntity, Long> {
}