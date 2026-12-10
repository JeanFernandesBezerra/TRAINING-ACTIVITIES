//entrada de dados
package Aulas;

import java.util.Scanner;

public class EntradaDeDados {
    public static void main(String[] args) {
        Scanner teclado = new Scanner(System.in);
        String nome = teclado.nextLine();
        float nota = teclado.nextFloat();
        System.out.printf("Seu nome é %s e sua nota é %.1f", nome, nota);

    }
}
