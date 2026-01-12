package core;

import core.produto.Produto;
import core.produto.Status;
import org.junit.jupiter.api.Test;

import java.math.BigDecimal;

import static org.junit.jupiter.api.Assertions.*;

class ProdutoTest {


    @Test
    void deveriaAtivarProduto() {
        var produto = Produto.builder()
                .nome("Produto Teste")
                .preco(new BigDecimal("100.00"))
                .build();
        produto.ativar();
        assertEquals(Status.ATIVO, produto.getStatus());
    }

    @Test
    void naoDeveriaAtivarProdutoQuandoPrecoNulo() {
        var produto = Produto.builder()
                .nome("Produto Teste")
                .build();
        Exception exception = assertThrows(RuntimeException.class, produto::ativar);
        assertEquals("Produto inválido para ativação", exception.getMessage());
    }

    @Test
    void naoDeveriaAtivarProdutoQuandoPrecoZero() {
        var produto = Produto.builder()
                .nome("Produto Teste")
                .preco(BigDecimal.ZERO)
                .build();
        var exception = assertThrows(RuntimeException.class, produto::ativar);
        assertEquals("Produto inválido para ativação", exception.getMessage());
    }

    @Test
    void naoDeveriaAtivarProdutoQuandoPrecoNegativo() {
        var produto = Produto.builder()
                .nome("Produto Teste")
                .preco(new BigDecimal("-50.00"))
                .build();
        var exception = assertThrows(RuntimeException.class, produto::ativar);
        assertEquals("Produto inválido para ativação", exception.getMessage());
    }


    @Test
    void deveriaInativarProduto() {
        var produto = Produto.builder()
                .nome("Produto Teste")
                .preco(BigDecimal.ZERO)
                .build();
        produto.inativar();
        assertEquals(Status.INATIVO, produto.getStatus());
    }

    @Test
    void naoDeveriaInativarProdutoQuandoPrecoNulo() {
        var produto = Produto.builder()
                .nome("Produto Teste")
                .build();
        Exception exception = assertThrows(RuntimeException.class, produto::inativar);
        assertEquals("Produto inválido para ativação", exception.getMessage());
    }

    @Test
    void naoDeveriaInativarProdutoQuandoPrecoMaiorQueZero() {
        var produto = Produto.builder()
                .nome("Produto Teste")
                .preco(new BigDecimal("10.00"))
                .build();
        var exception = assertThrows(RuntimeException.class, produto::inativar);
        assertEquals("Produto inválido para ativação", exception.getMessage());
    }

    @Test
    void naoDeveriaInativarProdutoQuandoPrecoNegativo() {
        var produto = Produto.builder()
                .nome("Produto Teste")
                .preco(new BigDecimal("-20.00"))
                .build();
        var exception = assertThrows(RuntimeException.class, produto::inativar);
        assertEquals("Produto inválido para ativação", exception.getMessage());
    }


}