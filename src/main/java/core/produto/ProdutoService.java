package core.produto;

import lombok.RequiredArgsConstructor;

@RequiredArgsConstructor
public class ProdutoService {

    public final ProdutoRepository produtoRepository;

    public void buscarProdutoPorId(String id) {
        produtoRepository.buscarPorId(id);
    }
}
