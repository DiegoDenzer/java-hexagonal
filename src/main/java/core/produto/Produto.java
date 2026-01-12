package core.produto;

import java.math.BigDecimal;
import java.util.Objects;

import lombok.*;


@Getter
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class Produto {

    private String id;
    private String nome;
    private BigDecimal preco;
    private Status status;

    public void ativar() {

        if (Objects.isNull(this.getPreco())) {
            throw new RuntimeException("Produto inválido para ativação");
        }

        if (this.getPreco().compareTo(BigDecimal.ZERO) <= 0) {
            throw new RuntimeException("Produto inválido para ativação");
        }

        this.status = Status.ATIVO;

    }

    public void  inativar() {
        if (Objects.isNull(this.getPreco())) {
            throw new RuntimeException("Produto inválido para ativação");
        }
        if (this.getPreco().compareTo(BigDecimal.ZERO) != 0) {
            throw new RuntimeException("Produto inválido para ativação");
        }
        this.status = Status.INATIVO;
    }


}
