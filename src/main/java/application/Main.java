package application;

import application.lista.ListaSimples;


public class Main {
    public static void main(String[] args) {
        // Declaração de Vetores
        int [] numeros = new int[5];

        // Declaração de Matrizes
        int[][] matriz = new int[5][3];

        // Declaração de Listas
        ListaSimples lista = new ListaSimples();
        lista.add("First");
        lista.add("Second");
        lista.add("Third");
        lista.remove(1);

        System.out.println(lista);
    }
}

