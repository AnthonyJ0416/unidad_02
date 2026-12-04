package ec.edu.uce.pa.grupo.u2.pedidos.application;

import java.util.List;
import java.util.Optional;

import ec.edu.uce.pa.grupo.u2.pedidos.domain.model.Caja;
import ec.edu.uce.pa.grupo.u2.pedidos.domain.repository.CajaRepository;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import jakarta.transaction.Transactional;

@ApplicationScoped
@Transactional
public class CajaService {

    @Inject
    private CajaRepository cajaRepository;

    public void guardar(Caja caja) {
        this.cajaRepository.create(caja);
    }

    public Optional<Caja> buscarPorID(Integer id) {
        return this.cajaRepository.read(id);
    }

    public Optional<Caja> buscarPorNumero(String numero) {
        return this.cajaRepository.readByNumero(numero);
    }

    public List<Caja> readAll() {
        return this.cajaRepository.readAll();
    }

    public void actualizar(Caja caja) {
        this.cajaRepository.update(caja);
    }

    public void eliminar(Integer id) {
        this.cajaRepository.delete(id);
    }

    // Named
    public Optional<Caja> buscarPorNumeroNamed(String numero) {
        return this.cajaRepository.readByNumeroNamed(numero);
    }

    public Optional<Caja> buscarPorEstadoNamed(boolean isAbierta) {
        return this.cajaRepository.readByEstadoNamed(isAbierta);
    }

    // Named Native
    public Optional<Caja> buscarPorNumeroNamedNative(String numero) {
        return this.cajaRepository.readByNumeroNamedNative(numero);
    }

    public Optional<Caja> buscarPorEstadoNamedNative(boolean isAbierta) {
        return this.cajaRepository.readByEstadoNamedNative(isAbierta);
    }
}