package lista;

public interface IteradorLista<T> {

    boolean temProximo();
    T proximo();
    boolean temAnterior();
    T anterior();
}