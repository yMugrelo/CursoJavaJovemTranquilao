package com.muriloCursoTranquilao;

import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Date;

public class EstruturaDeDecisao {

    public static void main(String[] args) throws ParseException {
        numeroPar();
        StringIgual();
        Datas();
    }

    private static void numeroPar() {
        int numero = 2;

        if(numero % 2 == 0){
            System.out.println("Par");
        }else{
            System.out.println("Impar");
        }
    }

    private static void StringIgual() {
        String frase = "Hoje e segunda as seis da tarde";

        if(frase.contains("domingo a noite") || frase.contains("segunda")){
            if(frase.contains("seis da tarde")){
                System.out.println("Hora de alegria");
            }
            System.out.println("Dia de Tristeza!");
        }
        else if (frase.contains("sexta") || frase.contains("sabado")){
            System.out.println("Dia de alegria");
        }
        else{
            System.out.println("Dia normal!");
        }
    }

    private static void Datas() throws ParseException {
        Date data = new SimpleDateFormat("dd/MM/yyyy").parse("04/04/2026");

        if(data.before(new Date())){
            System.out.println("Esse dia ja passou!");
        }else{
            System.out.println("Esse dia esta por vir!");
        }
    }
}