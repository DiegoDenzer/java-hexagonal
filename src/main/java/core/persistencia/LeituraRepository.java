package core.persistencia;

import java.util.List;
import java.util.Optional;

public interface LeituraRepository<T> {

    Optional<T> buscarPorId(String id);

    List<T> listarTodos();

}
