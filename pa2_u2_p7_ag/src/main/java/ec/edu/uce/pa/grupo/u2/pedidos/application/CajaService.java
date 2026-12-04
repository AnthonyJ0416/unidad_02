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

    public Optional<Caja> buscarPorId(Integer id) {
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

    public Optional<Caja> readByNumeroNative(String numero) {
        return this.cajaRepository.readByNumeroNative(numero);
    }

    public List<Caja> buscarTodosNative() {
        return this.cajaRepository.buscarTodosNative();
    }
}