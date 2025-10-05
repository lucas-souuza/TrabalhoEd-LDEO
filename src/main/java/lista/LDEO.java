package lista;

import java.util.Comparator;

/**
 * Implementa uma Lista Duplamente Encadeada Ordenada(LDEO)
 * @param <T> Tipo a ser armazenado na lista
 */
public class LDEO<T> implements IListaOrdenada<T>, IteradorLista<T> {

    private No  head;
    private No  tail;
    private int qtdItens;
    private final Ordenacao ordem;
    private final Comparator<T> comparador;
    private No atual;


    public enum Ordenacao { ASC, DESC }

    //Construtor padrao da LDEO
    public LDEO(Ordenacao ordem, Comparator<T> comparador){
        this.ordem = ordem;
        this.comparador = comparador;
        this.head = null;
        this.tail = null;
        this.qtdItens = 0;
        this.atual = null;
    }

	/**
	 * Implementa o nó da lista encadeada. Armazena o item propriamente
	 * dito e uma referência para o próximo nó
	 */
    private class No {
        public T  item;
        public No prox;
        public No ant;

        public No(T item) {
            this.item = item;
            this.prox = null;
            this.ant = null;
        }
    }

    @Override
    public boolean inserir(T e) {
        No aux, no;

        // Cria o NÓ
        try {
            no = new No(e);
        } catch (OutOfMemoryError ex) {
            return false;
        }
        //nao ha itens na lista
        if (head == null) {

            head = no;
            tail = no;
            qtdItens++;
            return true;

        }
        aux = head;
        while (aux != null) {
            if (this.ordem == Ordenacao.ASC && this.comparador.compare(e, aux.item) < 0
             || this.ordem == Ordenacao.DESC && this.comparador.compare(e, aux.item) > 0) {

                // caso o item seja menor que o head (insercao no inicio)
                if (aux == head) {
                    no.prox = head;
                    head.ant = no;
                    head = no;
                }
                // faz a troca quando o item da lista for maior/menor que o item que queremos inserir
                else {
                    no.prox = aux;
                    aux.ant.prox = no;
                    no.ant = aux.ant;
                    aux.ant = no;
                }
                qtdItens++;
                return true;
            }

                aux = aux.prox;
            }
            // se chegou no fim e o aux for nulo, o item eh o ultimo (tail)
                tail.prox = no;
                no.ant = tail;
                tail = no;


            qtdItens++;
            return true;
    }

    @Override
    public T alterar(int p, T e) {
        No aux;
        T old;
        
        // Verifica se P é válido
        if (p < 0 || p >= qtdItens)
            return null;
        
        aux = localizarNo(p);
        old = aux.item;
        removerPosicao(p);
        inserir(e);
        
        return old;
    }

    @Override
    public T removerInicio() {
        No no;
        T item;
        
        if (qtdItens == 0)
            return null;
        
        no = head;
        head = head.prox;
        if (head!=null)
            head.ant = null;

        if (head == null)
            tail = null;
        
        item = no.item;
        no.item = null;
        no.prox = null;
        
        qtdItens--;
        
        return item;
    }

    @Override
    public T removerFim() {
        No ultimo;
        T item;
        
        if (qtdItens == 0)
            return null;
        
        if (qtdItens == 1)
            return removerInicio();
        
        // Localiza o penultimo nó
        tail = localizarNo(qtdItens-2);
        
        // Localiza último nó
        ultimo = tail.prox;
 
        tail.prox = null;
        
        item = ultimo.item;
        ultimo.item = null;
        ultimo.ant = null;

        qtdItens--;
        
        // Retorna o item removido
        return item;
    }

        
    @Override
    public T removerPosicao(int p) {
        No no, aux, proximo;
        T item;
        
        // Verifica se P é válido
        if (p < 0 || p >= qtdItens)
            return null;
        
        // Se P é a primeira posição, então é uma remoção do início
        // Se P é a ultima posição, então é uma remoção do fim
        if (p == 0)
            return removerInicio();
        else if (p == qtdItens-1)
            return removerFim();
        
        // AUX = nó da posição p-1
        aux = localizarNo(p-1);
        //No = item a ser removido
        no = aux.prox;
        //o prox no vai receber o proximo do no a ser retirado
        proximo = no.prox;
        aux.prox = proximo;

        if (proximo != null) {
            proximo.ant = aux;
        }

        item = no.item;
        no.item = null;
        no.prox = null;
        no.ant = null;
        
        qtdItens--;
        return item;
    }
    
    @Override
    public T remover(T e) {
        if (e != null) {
            int p = posicao(e);
            
            if (p != -1) {
                T old = getItem(p);
                
                removerPosicao(p);
                
                return old;
            }
        }
        
        return null;
    }

    @Override
    public T getItem(int p) {
        if (p < 0 || p >= qtdItens)
            return null;
        
        No aux = localizarNo(p);
        
        return aux.item;
    }

    @Override
    public boolean contem(T e) {
        return posicao(e) != -1;
    }

    @Override
    public int posicao(T e) {
        No aux = head;
        int p = 0;
        
        while (aux != null) {
            if (e.equals(aux.item))
                return p;
            aux = aux.prox;
            p++;

        }
        
        return -1;
    }

    @Override
    public int quantidade() {
        return qtdItens;
    }

    @Override
    public boolean estaVazia() {
        return head == null;
    }
    
    @Override
    public void removerTodos() {
        No aux;
        
        while (head != null) {
            aux = head;
            head = head.prox;
            aux.item = null;
            aux.prox = null;
            aux.ant = null;
        }

        tail = null;
        
        qtdItens = 0;
    }
    
    /**
     * Retorna uma string com os itens da lista no formato [e1, e2, e3, ..., en].
     */
    @Override
    public String toString() {
        StringBuilder buffer = new StringBuilder();
        
        buffer.append("[");
        
        if (head != null) {
            No aux = head;
            
            while (aux.prox != null) {
                buffer.append(aux.item);
                buffer.append(", ");
                aux = aux.prox;
            }

            buffer.append(aux.item);
        }
        
        buffer.append("]");
        
        return buffer.toString();
    }
    
    /**
     * Retorna o nó da posição P.
     */
    private No localizarNo(int p) {

        if (p < 0 || p >= qtdItens) {
            throw new IndexOutOfBoundsException("Posição inválida: " + p);
        }

        No aux = head;

        while (p > 0) {
            aux = aux.prox;
            p--;
        }
        return aux;


    }
    @Override
    public boolean temProximo() {
        // se ainda não começou, tem próximo se a lista não está vazia
        if (atual == null) {
            return head != null;
        }
        return atual.prox != null;
    }

    @Override
    public T proximo() {
        //Caso não tenha próximo
        if (!temProximo()) return null;

        //Se estiver no começo
        if (atual == null) {
            atual = head;
        } else {
            atual = atual.prox;
        }
        return atual.item;
    }

    @Override
    public boolean temAnterior() {
        // Se tiver no primeiro item ainda
        if (atual == null) {
            return false;
        }
        return atual.ant != null;
    }

    @Override
    public T anterior() {
        if (!temAnterior()) return null;

        atual = atual.ant;
        return atual.item;
    }

    //metodo auxiliar caso o usuario queira reutilizar o interador
    public void resetInterador(){
        this.atual = null;
    }

}