package core.persistencia;

public interface Persistencia<T> extends LeituraRepository<T>, EscritaRepository<T> {
}
