package adapters.db;

import core.produto.Produto;
import core.produto.ProdutoRepository;

import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;

public class ProdutoInMemoria implements ProdutoRepository {

    Map<String, Produto> produtos = new HashMap<>();

    @Override
    public void salvar(Produto entidade) {
        produtos.put(entidade.getId(), entidade);
    }

    @Override
    public void deletar(String id) {
        produtos.remove(id);
    }

    @Override
    public Optional<Produto> buscarPorId(String id) {
        return Optional.ofNullable(produtos.get(id));
    }

    @Override
    public List<Produto> listarTodos() {
        return List.copyOf(produtos.values());
    }
}
