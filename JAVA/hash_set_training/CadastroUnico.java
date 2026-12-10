package training.hash_set_training;

import java.util.HashSet;

public class CadastroUnico {
    public static void main(String[] args) {
        HashSet<String> emailsCadastrados = new HashSet<>();

        System.out.println(emailsCadastrados.add("jean@email.com")); // true (cadastrou)
        System.out.println(emailsCadastrados.add("jean@email.com")); // false (já existia)

        if (!emailsCadastrados.add("jean@email.com")) {
            System.out.println("Erro: Este e-mail já está em uso!");
        }
    }
}
