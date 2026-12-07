package training.linked_list_training.editor_texto;

import java.util.Scanner;

public class EditorTextoMain {
    public static void main(String[] args) {
        EditorTexto acao = new EditorTexto();
        Scanner entradaDados = new Scanner(System.in);
        while(true){
            System.out.println("\n1 - Executar acao" + "\n2 - Desfazer acao" + "\n3 - Mostrar historico" + "\n4 - sair");
            int opcao = entradaDados.nextInt();

            if (opcao == 4) {
                break;
            }

            switch (opcao) {
                case 1:
                    System.out.print("\nDigite o que a acao faz: ");
                    entradaDados.nextLine();
                    acao.executarAcao(entradaDados.nextLine());
                    break;

                case 2:
                    try{
                        acao.desfazer();
                    }catch(IllegalStateException e){
                        System.out.println("\nErro ao desfazer acao: " + e.getMessage());
                    }
                    break;

                case 3:
                    acao.mostrarHistoricoAcoes();
                    break;

                default:
                    System.out.println("\nopcao invalida!");
            }
        }

    }
}
