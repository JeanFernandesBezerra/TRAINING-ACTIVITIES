package training.hash_set_training;

import java.util.HashSet;

public class SemDuplicatas {
    public static void main(String[] args) {
        HashSet<String> convidados = new HashSet<>();

        convidados.add("Jean");
        convidados.add("Kamille");
        convidados.add("Jean"); // Será ignorado pelo HashSet

        System.out.println("Lista final: " + convidados); // [Kamille, Jean]
        System.out.println("Total de pessoas: " + convidados.size()); // 2
    }
}