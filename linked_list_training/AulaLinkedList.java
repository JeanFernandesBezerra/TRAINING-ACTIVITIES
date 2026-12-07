package training.linked_list_training;

import java.util.LinkedList;

public class AulaLinkedList {
    public static void main(String[] args) {
        LinkedList<String> historicoNavegacao = new LinkedList<>();

        historicoNavegacao.add("google.com");
        historicoNavegacao.addLast("github.com"); // Faz o mesmo que o add(), mas deixa a intenção explícita

        historicoNavegacao.addFirst("youtube.com");

        // Ordem atual: [youtube.com, google.com, github.com]
        System.out.println("Histórico atual: " + historicoNavegacao);

        System.out.println("Página mais recente (topo): " + historicoNavegacao.getFirst());
        System.out.println("Página mais antiga (base): " + historicoNavegacao.getLast());

        // Removendo das pontas de forma instantânea
        String paginaFechada = historicoNavegacao.removeFirst(); // Tira "youtube.com"
        System.out.println("Fechou: " + paginaFechada);

        // Percorrer do jeito certo com o for-each
        // Nunca usar for(int i=0; i < size(); i++) com .get(i) no LinkedList
        // Motivo: ele reinicia a lista para pecorrer, com o for-each,ele salva de onde estava
        System.out.println("\nPáginas restantes:");
        for (String site : historicoNavegacao) {
            System.out.println("-> " + site);
        }
    }
}