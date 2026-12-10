package aula005;

public class Banco {
    //ATRIBUTOS
    public int numConta;
    protected String tipo;
    private String dono;
    private double saldo;
    private boolean status;

    //METODOS
    public void estadoAtual(){
        System.out.println("=-".repeat(10));
        System.out.println(
                "Conta: " + this.getnumConta() +
                "\nTipo: " + this.gettipo() +
                "\nDono: " + this.getdono() +
                 "\nSaldo: " + this.getsaldo() +
                 "\nStatus: " + this.getstatus()

        );
        System.out.println("=-".repeat(10));

    }

    public void abrirConta(String conta){
        settipo(conta);
        setstatus(true);

        if (conta == "CC"){
            this.setsaldo(50);
        }
        else{
            this.setsaldo(150);
        }
        System.out.printf("conta %s aberta!\n", this.getdono());
    }

    public void fecharConta(){
        if (this.getsaldo() > 0){
            System.out.println("conta com dinheiro");
        }
        else if(this.getsaldo() < 0){
            System.out.println("conta em dêbito");
        }
        else{
            this.setstatus(false);
            System.out.println("conta fechada");
        }
    }

    public void depositar(double valDep){
        if (this.getstatus()){
           this.setsaldo(this.getsaldo() + valDep);
            System.out.println("depositado R$"+valDep+" com sucesso em "+ this.getdono());
        }
        else{System.out.println("erro ao depositar");}
    }

    public void sacar(double valSaq){
        if (this.getstatus()){
            if (valSaq <= this.getsaldo()){
                this.setsaldo(this.getsaldo() - valSaq);
                System.out.println( "saque de R$"+valSaq+" em "+this.getdono());
            }
            else{
                System.out.println( "Saque maior que R$"+this.getsaldo());
            }
        }
        else{
            System.out.println("impossível sacar");
        }

    }

    public void pagarMesal(){
        double valPagar = 0;
        if (this.gettipo() == "CC"){
            valPagar = 12;
        }
        else if(gettipo() == "CP"){
            valPagar = 20;
        }
        if(this.getstatus()){
            if(this.getsaldo() == valPagar){
                this.setsaldo(this.getsaldo() - valPagar);
            }
            else{System.out.println("saldo insuficiente");
            }
        }
        else{System.out.println( "impossivel pagar");}
    }

    // METODOS ESPECIAIS
    // NUMCONTA
    public int getnumConta(){
        return numConta;
    }

    public int setnumConta(int numConta){
       return this.numConta = numConta;
    }

    // TIPO
    public String gettipo(){
        return tipo;
    }

    public String settipo(String tipo){
        return this.tipo = tipo;
    }

    // DONO
    public String getdono(){
        return dono;
    }

    public String setdono(String dono){
        return this.dono = dono;
    }

    // SALDO
    public double getsaldo(){
        return saldo;
    }

    public double setsaldo(double valSal) {
        return this.saldo = valSal;
    }

    // STATUS
    public boolean getstatus(){
        return status;
    }

    public boolean setstatus(boolean status){
        return this.status = status;
    }
}