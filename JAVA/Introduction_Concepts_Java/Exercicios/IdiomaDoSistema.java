//IDIOMA DO SISTEMA
package Exercicios;

import java.util.Locale;

public class IdiomaDoSistema {
    public static void main(String[] args) {
        Locale idioma = Locale.getDefault();
        System.out.println("o idioma do computador é");
        System.out.println(idioma.getDisplayLanguage());
    }
}
