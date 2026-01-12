package adapters.db;

import core.produto.Produto;
import core.produto.ProdutoRepository;

import java.util.List;
import java.util.Optional;


public class ProdutoJpa implements ProdutoRepository {


    @Override
    public void salvar(Produto entidade) {

    }

    @Override
    public void deletar(String id) {

    }

    @Override
    public Optional<Produto> buscarPorId(String id) {
        return Optional.empty();
    }

    @Override
    public List<Produto> listarTodos() {
        return List.of();
    }
}
