package jpoo_gemini_2;

// Classe Mãe (Superclasse)
abstract class Veiculo {
    String marca;
    public Veiculo(String marca){
        this.marca = marca;
    }

    public void buzinar(){
        System.out.println("Bibim!");
    }

    public void mover(){
        System.out.println("o veiculo está se mexendo");
    }

    public abstract void ligarArCondicionado();
}

interface buzinavel{
    void tocarBuzina();
}

// Classe Filha (Subclasse) - Herda de Dispositivo
class Carro extends Veiculo implements buzinavel{
    int qntdPortas;

    // Construtor
    public Carro(String marca, int qntdPortas){
        super(marca);
        this.qntdPortas = qntdPortas;
    }
    // Metodo proprio da classe filha
    public String abrirPorta(){
        if(this.qntdPortas > 1){
            return "Portas abertas!";
        }
        return "Porta Aberta!";
    }

    @Override
    public void ligarArCondicionado(){
        System.out.println("Ar condicionado ligado!");
    }

    @Override
    public void mover(){
        System.out.println("o carro está rodando sobre 4 rodas");
    }

    @Override
    public void tocarBuzina(){}


}

// Classe Principal
class Main{
    public static void main(String[] args) {
        Carro novoCarro = new Carro("Ford",1);
        novoCarro.buzinar();
        System.out.println(novoCarro.abrirPorta());
        novoCarro.mover();
        novoCarro.ligarArCondicionado();
    }
}
