package training.hash_set_training;

import java.util.ArrayList;
import java.util.HashSet;

public class LimparLista {
    public static void main(String[] args) {
        ArrayList<Integer> numerosComRepeticao = new ArrayList<>();
        numerosComRepeticao.add(10);
        numerosComRepeticao.add(20);
        numerosComRepeticao.add(10);
        numerosComRepeticao.add(30);

        // Converte o ArrayList para HashSet removendo as duplicatas
        HashSet<Integer> numerosUnicos = new HashSet<>(numerosComRepeticao);

        System.out.println("Números únicos: " + numerosUnicos);
    }
}