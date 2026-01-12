package core.persistencia;

public interface EscritaRepository<T> {


    void salvar(T entidade);

    void deletar(String id);




}
