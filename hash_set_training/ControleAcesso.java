package training.hash_set_training;

import java.util.HashSet;

public class ControleAcesso {
    public static void main(String[] args) {
        HashSet<String> crachasAtivos = new HashSet<>();
        crachasAtivos.add("A101");
        crachasAtivos.add("B202");

        // Busca instantânea
        if (crachasAtivos.contains("A101")) {
            System.out.println("Acesso liberado para A101.");
        }

        // Remoção direta pelo valor
        crachasAtivos.remove("A101");
        System.out.println("A101 ainda está ativo? " + crachasAtivos.contains("A101")); // false
    }
}