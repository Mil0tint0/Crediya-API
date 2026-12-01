// TipoPrestamoRepository.java
package co.com.crediya.model.tipoprestamo.gateways;
import co.com.crediya.model.tipoprestamo.TipoPrestamo;
public interface TipoPrestamoRepository {
    TipoPrestamo findById(Long id);
}