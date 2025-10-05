package main;

import lista.IListaOrdenada;
import lista.LDEO;

import java.util.Comparator;

public class Main {

	public static void main(String[] args) {


		IListaOrdenada<Integer> lteste = new LDEO<Integer>(LDEO.Ordenacao.ASC, Comparator.naturalOrder());
		lteste.inserir(10);
		lteste.inserir(9);
		lteste.inserir(8);
		lteste.inserir(1);
		lteste.inserir(29);
		lteste.inserir(14);
		lteste.inserir(4);
		System.out.println(lteste);
		lteste.alterar(2, 15);
		lteste.removerFim();
		lteste.removerInicio();
		lteste.alterar(0, 1);
		lteste.alterar(1, -14);
		System.out.println(lteste);

		IListaOrdenada<Integer> lteste1 = new LDEO<Integer>(LDEO.Ordenacao.DESC, Comparator.naturalOrder());

		lteste1.inserir(10);
		lteste.inserir(9);
		lteste1.inserir(8);
		lteste1.inserir(1);
		lteste1.inserir(29);
		lteste1.inserir(14);
		lteste1.inserir(4);

		System.out.println(lteste1);

		IListaOrdenada<Character> lista2 = new LDEO<Character>(LDEO.Ordenacao.ASC, Comparator.naturalOrder());

//        IListaOrdenada<Object> lista3 = new LDEO<Object>(LDEO.Ordenacao.ASC, (o1, o2) ->
//		{return o1 == o2;});
		LDEO<Aluno> lista4 = new LDEO<>(LDEO.Ordenacao.ASC, (o1, o2) ->
                o1.getNome().compareToIgnoreCase(o2.getNome()));

//		lista1.inserirFim(2);
//		lista1.inserirFim(4);
//		lista1.inserirFim(6);
//		lista1.inserirFim(8);
//		lista1.inserirFim(10);
//		lista1.removerPosicao(2);
//		lista1.inserirPosicao(2,  5);
//		lista1.alterar(1, 3);
//		lista1.removerInicio();
//		lista1.removerFim();

		lista2.inserir('A');
		lista2.inserir('C');
		lista2.inserir('E');
		lista2.inserir('G');
		lista2.inserir('I');
		lista2.removerPosicao(2);
		lista2.inserir('2');
		lista2.alterar(1, 'B');
		lista2.removerInicio();
		lista2.removerFim();
//
//        lista3.inserir(1);
//        lista3.inserir('A');
//        lista3.inserir("João");

		lista4.inserir(new Aluno(123, "João da Silva"));
		lista4.inserir(new Aluno(456, "Beatriz Peixoto"));
		lista4.inserir(new Aluno(789, "Carlos Carvalho"));
		lista4.inserir(new Aluno(223, "Chocolate Nopasso"));
		lista4.inserir(new Aluno(342, "Merlin de Sousa"));
		lista4.inserir(new Aluno(143, "Leandro Nunes"));
		lista4.inserir(new Aluno(773, "Otenário Márcio"));
		lista4.inserir(new Aluno(144, "Asguardo Minto"));
		lista4.inserir(new Aluno(467, "Xelofone Lopes"));
		lista4.inserir(new Aluno(875, "Honório Mendes"));
		lista4.inserir(new Aluno(345, "Astrovaldo Silva"));
		lista4.inserir(new Aluno(653, "Leôncio Maverique"));
		lista4.inserir(new Aluno(454, "Potro Jonas"));
		lista4.inserir(new Aluno(351, "Morcovo Neves"));
		lista4.inserir(new Aluno(235, "Salgado Filho"));

//		System.out.println(lista1);
		System.out.println(lista2);
//		System.out.println(lista3);
//		System.out.println(lista4);

		while (lista4.temProximo()){
			System.out.println(lista4.proximo());
		}
		// metodo auxiliar para rodar o iterator denovo
		lista4.resetInterador();

		while (lista4.temProximo()){
			System.out.println(lista4.proximo());
		}

//		while (lista4.temAnterior()) {
//			System.out.println(lista4.anterior());
//		}

	}

}
