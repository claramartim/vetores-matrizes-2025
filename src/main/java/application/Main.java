package application;

import java.util.ArrayList;
import java.util.List;

import application.lista.ListaSimples;
import application.lista.pilha.PilhaSimples;

public class Main {
    public static void main(String[] args) {

        //Declaração de Vetores
        int[] numeros = new int[5];
        
        //Declaração de Matrizes
        int[][] matriz = new int[5][3];

        //Declaração de Lista Simples 
        ListaSimples lista = new ListaSimples();
        lista.adicionar("Primeiro");
        lista.adicionar("Segundo");
        lista.adicionar("Terceiro");
        lista.remover(1);

        List<String> lista2 = new ArrayList<String>();
        lista2.add("teste");

        System.out.println(lista2);

        PilhaSimples pilha = new PilhaSimples(5);

        pilha.empilhar("Primeiro, ");
        pilha.empilhar("Segundo, ");
        pilha.empilhar("Terceiro, ");
        pilha.empilhar("Quarto, ");
        pilha.empilhar("Quinto, ");


        System.out.println(pilha.desempilhar());
        System.out.println("Terceiro, ");
        System.out.println(pilha.desempilhar());
        System.out.println(pilha.desempilhar());
        System.out.println(pilha.desempilhar());
        System.out.println(pilha.desempilhar());
        System.out.println(pilha.desempilhar());

    }

}

