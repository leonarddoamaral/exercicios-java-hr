package com.example;
public class Duality {
    public static void imprimirAnimado(String mensagem, long atrasoMillis) {
        for (char caractere : mensagem.toCharArray()) {
            System.out.print(caractere);
            // Garante que o caractere seja exibido imediatamente
            System.out.flush(); 
            try {
                // Pausa a thread atual pelo tempo especificado
                Thread.sleep(atrasoMillis); 
            } catch (InterruptedException e) {
                // Trata a exceção se a thread for interrompida
                Thread.currentThread().interrupt(); 
                System.err.println("A impressão animada foi interrompida.");
            }
        }
        // Pula para a próxima linha no final da mensagem
        System.out.println(); 
    }
    public static void main(String[] args) {
        String texto = "I push my fingers into my";
        long velocidade = 78; // Atraso de 70 milissegundos por caractere
        System.out.println("Iniciando animação...");
        imprimirAnimado(texto, velocidade);
        texto = "eyeeeeees";
        velocidade = 120;
        imprimirAnimado(texto, velocidade);
        System.out.println("Animação concluída.");
    }
}
