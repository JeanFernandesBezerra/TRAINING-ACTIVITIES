/*Atividade 2: Sistema de Ctrl + Z (Pilha de Ações — LIFO: Last-In, First-Out)
Objetivo: Usar o LinkedList como uma pilha de histórico ativo, manipulando exclusivamente o topo (First) e tratando erros quando a pilha estiver vazia.

O que fazer:

Crie uma classe EditorTexto com um atributo privado private LinkedList<String> historicoAcoes = new LinkedList<>();.

Crie o metodo public void executarAcao(String acao) que adiciona a ação no topo da lista (addFirst) e imprime: "Ação realizada: " + acao.

Crie o metodo public void desfazer() que:

Verifica se a lista está vazia (isEmpty()). Se estiver, lança uma IllegalStateException("Nada para desfazer!").

Caso contrário, remove e retorna a última ação feita usando removeFirst() e imprime: "Desfeito: " + acaoRemovida.

Crie o metodo public void mostrarHistorico() para exibir todas as ações pendentes do topo até a base.

Na classe Main, simule 3 ações ("Digitou título", "Negritou texto", "Inseriu imagem"), chame desfazer() 4 vezes dentro de um bloco try-catch para capturar a exceção na quarta tentativa.*/

package training.linked_list_training.editor_texto;

import java.util.LinkedList;

public class EditorTexto {
    private LinkedList<String> historicoAcoes = new LinkedList<>();

    public void executarAcao(String acao) {
        // addFirst garante que a ação mais recente fique sempre no topo (índice 0)
        historicoAcoes.addFirst(acao);
        System.out.println("Ação realizada: " + acao);
    }

    public void desfazer() {
        if (historicoAcoes.isEmpty()) {
            throw new IllegalStateException("Nada para desfazer!");
        }
        // removeFirst arranca exatamente o item do topo
        String acaoRemovida = historicoAcoes.removeFirst();
        System.out.println("Desfazendo ação: " + acaoRemovida);
    }

    public void mostrarHistoricoAcoes() {
        System.out.println("\nMostrando histórico (do mais recente ao mais antigo):");
        if (!historicoAcoes.isEmpty()) {
            for (String acao : historicoAcoes) {
                System.out.println(" -> " + acao);
            }
            System.out.println();
        } else {
            System.out.println("Nenhum histórico!");
        }
    }
}
