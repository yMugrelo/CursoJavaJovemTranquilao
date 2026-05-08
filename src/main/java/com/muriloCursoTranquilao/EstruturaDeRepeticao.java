package com.muriloCursoTranquilao;

import java.util.ArrayList;
import java.util.List;

public class EstruturaDeRepeticao {

    public static void main(String[] args) {
        listaDePalavras();
        forClassico();
        //forPuro();
        inverteString();
    }
    private static void listaDePalavras(){
        ArrayList<String> palavrasList = new ArrayList<>();

        palavrasList.add("Zumba");
        palavrasList.add("Tranquilismo");
        palavrasList.add("Curso");


        for(String palavra: palavrasList) {
            System.out.println(palavra);
        }
        System.out.println("\n");
    }
    private static void forClassico(){
        ArrayList<String> palavrasList = new ArrayList<>();

        palavrasList.add("Zumba");
        palavrasList.add("Tranquilismo");
        palavrasList.add("Curso");


        for(int i = 1; i < palavrasList.size(); i++) {
            System.out.println(palavrasList.get(i));
        }
    }
    private static void forPuro(){
        for(int i = 0; i <= 10; i++){
            System.out.println(i);
        }
    }
    public static void inverteString() {
        String normal = "Murilo";
        String invertida = "";
        for (int i = normal.length() - 1; i >= 0; i--) {
            invertida = invertida + normal.charAt(i);

        }
        System.out.println(invertida);
    }

}

