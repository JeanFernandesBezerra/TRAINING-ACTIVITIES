package jpoo_gemini_3;

interface Eletrico{
    void carregarBateria();
}

abstract class Veiculo{
    private String modelo;

    public abstract void ligar();

    //construct
    public Veiculo(String modelo){
        this.modelo = modelo;
    }

    public String getModelo(){
        return modelo;
    }

    public void setModelo(String modelo){
        this.modelo = modelo;
    }

}

class CarroEletrico extends Veiculo implements Eletrico{
    //contruct
    public CarroEletrico(String marca){
        super(marca);
    }

    @Override
    public void carregarBateria() {
        System.out.println("Carregando Bateria");
    }

    @Override
    public void ligar() {
        System.out.println("Ligando Bateria");
    }


}


public class Main {
    static void main() {
        CarroEletrico novoCarroEletrico = new CarroEletrico("Renault");
        System.out.println(novoCarroEletrico.getModelo());
        novoCarroEletrico.carregarBateria();
        novoCarroEletrico.ligar();
    }
}
