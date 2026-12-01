package co.com.crediya.jpa;

import co.com.crediya.jpa.Entity.SolicitudEntity;
import co.com.crediya.jpa.Mapper.SolicitudMapper;
import co.com.crediya.model.solicitud.Solicitud;
import co.com.crediya.model.solicitud.gateways.SolicitudRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Repository;
import org.springframework.transaction.annotation.Transactional;

@Slf4j
@Repository
@RequiredArgsConstructor
public class SolicitudAdapter implements SolicitudRepository {
    private final SolicitudJPARepository jpaRepository;

    @Override
    @Transactional
    public Solicitud save(Solicitud solicitud) {
        log.info("Guardando solicitud para doc: {}", solicitud.getDocumentoIdentidad());
        SolicitudEntity entity = SolicitudMapper.toEntity(solicitud);
        return SolicitudMapper.toDomain(jpaRepository.save(entity));
    }
}