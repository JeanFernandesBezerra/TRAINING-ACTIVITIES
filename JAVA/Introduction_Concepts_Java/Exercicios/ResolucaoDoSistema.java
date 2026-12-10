//RESOLUÇÃO DO SISTEMA
package Exercicios;

import java.awt.Dimension;
import java.awt.Toolkit;

public class ResolucaoDoSistema {
    public static void main(String[] args) {
        Toolkit toolkit = Toolkit.getDefaultToolkit();
        Dimension dimension = toolkit.getScreenSize();

        int largura = dimension.width;
        int altura = dimension.height;

        System.out.println("Largura: " + largura);
        System.out.println("Altura: " + altura);
    }
}
