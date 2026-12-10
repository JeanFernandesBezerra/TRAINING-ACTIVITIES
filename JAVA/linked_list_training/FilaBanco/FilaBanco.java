/*Atividade 1: Fila de Atendimento Bancário (FIFO — First-In, First-Out)

Objetivo: Praticar a inserção no final e a remoção no início da lista, simulando o comportamento real de uma fila onde a ordem de chegada importa e clientes prioritários furam a fila diretamente na ponta.

O que fazer:

Crie uma classe FilaBanco com um metodo main e instancie um LinkedList<String> fila = new LinkedList<>();.

Adicione 4 clientes comuns ao final da fila usando addLast() (ex: "Ana", "Bruno", "Carla", "Daniel").

Chegou uma cliente prioritária ("Sra. Helena"). Adicione-a diretamente no início da fila usando addFirst().

Exiba quem é o próximo a ser atendido sem removê-lo da fila (getFirst()), e quem é o último da fila (getLast()).

Simule o atendimento de duas pessoas removendo-as do início da fila com removeFirst() e imprimindo o nome de quem foi atendido.

Percorra e imprima os clientes que ainda estão aguardando usando o for-each.
*/

package training.linked_list_training;

import java.util.LinkedList;

public class FilaBanco {
    public static void main(String[] args) {
        LinkedList<String> fila = new LinkedList<>();

        fila.addLast("Jean");
        fila.addLast("Kamille");
        fila.addLast("Pericles");
        fila.addLast("Erica");

        fila.addFirst("Sra. Martina");

        System.out.println("Próximo atendimento: " + fila.getFirst());
        System.out.println("Último da fila: " + fila.getLast());

        String pessoaAtendida1 = fila.removeFirst();
        System.out.println("Pessoa atendida: " + pessoaAtendida1);

        String pessoaAtendida2 = fila.removeFirst();
        System.out.println("Pessoa atendida: " + pessoaAtendida2);

        System.out.println("\nAinda aguardando na fila:");
        for (String pessoaParaAtender : fila) {
            System.out.println("- " + pessoaParaAtender);
        }
    }
}