package co.com.crediya.jpa;

import co.com.crediya.jpa.Mapper.TipoPrestamoMapper;
import co.com.crediya.model.tipoprestamo.TipoPrestamo;
import co.com.crediya.model.tipoprestamo.gateways.TipoPrestamoRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Repository;

@Slf4j
@Repository
@RequiredArgsConstructor
public class TipoPrestamoAdapter implements TipoPrestamoRepository {
    private final TipoPrestamoJPARepository jpaRepository;

    @Override
    public TipoPrestamo findById(Long id) {
        log.info("Buscando tipo de prestamo ID: {}", id);
        return jpaRepository.findById(id).map(TipoPrestamoMapper::toDomain).orElse(null);
    }
}