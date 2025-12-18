package com.example;
import java.util.Scanner;

public class pLetraMaiuscula {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String frase = sc.nextLine();
        pLetraMaiuscula objeto = new pLetraMaiuscula();
        String fraseCapitalizada = objeto.capitalizarFrase(frase);
        System.out.println("Frase original: " + frase);
        System.out.println("Frase capitalizada: " + fraseCapitalizada);
        sc.close(); 
    }
    public String capitalizarFrase(String frase){
        if (frase == null || frase.isEmpty()) {
            return frase;
        }
        String[] palavras = frase.split("\\s+"); 
        StringBuilder fraseUp = new StringBuilder(); 
        for (String palavra : palavras) {
            if (palavra.isEmpty()) {
                continue;
            }
            String primeiraLetra = palavra.substring(0, 1).toUpperCase();
            String restante = palavra.substring(1).toLowerCase();
            fraseUp.append(primeiraLetra).append(restante).append(" ");
        }
        return fraseUp.toString().trim();
    }
}