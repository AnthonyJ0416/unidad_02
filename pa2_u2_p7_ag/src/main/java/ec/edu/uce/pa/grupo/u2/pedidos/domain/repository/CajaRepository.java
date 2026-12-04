package ec.edu.uce.pa.grupo.u2.pedidos.domain.repository;

import java.util.List;
import java.util.Optional;

import ec.edu.uce.pa.grupo.u2.pedidos.domain.model.Caja;

public interface CajaRepository {

    public void create(Caja caja);

    public Optional<Caja> read(Integer id);

    public void update(Caja caja);

    public void delete(Integer id);

    public Optional<Caja> readByNumero(String numero);

    public List<Caja> readAll();

    // Named
    public Optional<Caja> readByNumeroNamed(String numero);

    public Optional<Caja> readByEstadoNamed(boolean isAbierta);

    // Named Native
    public Optional<Caja> readByNumeroNamedNative(String numero);

    public Optional<Caja> readByEstadoNamedNative(boolean isAbierta);
}