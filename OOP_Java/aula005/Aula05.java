package aula005;

public class Aula05 {
   public static void main(String[] args) {
        Banco novaConta = new Banco();
        novaConta.setnumConta(111);
        novaConta.setdono("Jean");
        novaConta.abrirConta("CC");
        novaConta.depositar(100);
        novaConta.estadoAtual();

        Banco novaConta2 = new Banco();
        novaConta2.setnumConta(222);
        novaConta2.setdono("Kamille");
        novaConta2.abrirConta("CP");
        novaConta2.depositar(500);
        novaConta2.sacar(900);
        novaConta2.estadoAtual();
    }
}
