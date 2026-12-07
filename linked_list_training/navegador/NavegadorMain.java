package training.linked_list_training.navegador;

import java.util.Scanner;

public class NavegadorMain {
    static void main(String[] args) {
        Navegador historicoNavegacao = new Navegador("Pagina navegador");
        Scanner entradaDados = new Scanner(System.in);

        while(true){
            System.out.println("\n1 - Acessar pagina" + "\n2 - avancar pagina" + "\n3 - voltar pagina" + "\n4 - pagina atual"+ "\n5 - sair");
            int opcao = entradaDados.nextInt();

            if (opcao == 5) {
                break;
            }

            switch (opcao) {
                case 1:
                    System.out.print("\nDigite a pagina para acessar: ");
                    entradaDados.nextLine();
                    historicoNavegacao.acessarPagina(entradaDados.nextLine());
                    break;

                case 2:
                    try{
                        historicoNavegacao.avancarPagina();
                    }catch(IllegalStateException e){
                        System.out.println("\nErro ao avancar pagina: " + e.getMessage());
                    }
                    break;

                case 3:
                    try{
                        historicoNavegacao.voltarPagina();
                    }catch(IllegalStateException e){
                        System.out.println("\nErro ao avancar pagina: " + e.getMessage());
                    }
                    break;

                case 4:
                    System.out.println("pagina atual: " + historicoNavegacao.getPaginaAtual());
                    break;

                default:
                    System.out.println("\nopcao invalida!");
            }
        }


    }
}
