package com.muriloCursoTranquilao;

import java.lang.reflect.Array;
import java.util.ArrayList;

public class RepeticaoDecisao {
    public static void main(String[] args) {
        ArrayList<Integer> listaDeUmADez = new ArrayList<>();
        for (int i = 0; i <= 10; i++) {
            listaDeUmADez.add(i);
        }
        ArrayList<Integer> numerosPares = new ArrayList<>();
        ArrayList<Integer> numerosImpares = new ArrayList<>();

        for (Integer numero : listaDeUmADez) {
            if (numero % 2 == 0) {
                numerosPares.add(numero);
            } else {
                numerosImpares.add(numero);
            }
        }
        System.out.println("Numeros pares: ");
        for (Integer numeroPar : numerosPares) {
            System.out.println(numeroPar);
        }
        System.out.println("\nNumeros impares: ");
        for (Integer numeroImpar : numerosImpares) {
            System.out.println(numeroImpar);
        }
    }

}
