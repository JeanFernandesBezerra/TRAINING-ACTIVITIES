package JJavaRev001;
import java.util.Scanner;
public class NotaMaior {
    public static void main(String[] args) {
        Scanner teclado = new Scanner(System.in);

        float[] listNum = new float[3];

        for (int pscNum = 0; pscNum < listNum.length; pscNum++) {
            System.out.print(pscNum + 1 + "° num: ");
            listNum[pscNum] = teclado.nextFloat();
        }
        float maiorNum = listNum[0];
        float menorNum = listNum[0];

        for (int pscNum = 1; pscNum < listNum.length; pscNum++) {
            if (maiorNum < listNum[pscNum]) {
                maiorNum = listNum[pscNum];
            }
            if (menorNum > listNum[pscNum]) {
                menorNum = listNum[pscNum];
            }
        }
        System.out.println("Maior num:" + maiorNum);
        System.out.println("Menor num:" + menorNum);

    }
}


