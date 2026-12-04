package ec.edu.uce.pa.grupo.u2.pedidos.domain.repository;

import java.util.List;
import java.util.Optional;

import ec.edu.uce.pa.grupo.u2.pedidos.domain.model.Caja;

public interface CajaRepository {
    void create(Caja caja);

    Optional<Caja> read(Integer id);

    Optional<Caja> readByNumero(String numero);

    List<Caja> readAll();

    void update(Caja caja);

    void delete(Integer id);

    Optional<Caja> readByNumeroNative(String numero);

    List<Caja> buscarTodosNative();
}