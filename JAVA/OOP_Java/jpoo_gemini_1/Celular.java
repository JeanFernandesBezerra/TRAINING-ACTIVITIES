package jpoo_gemini_1;



// Molde (Classe)
class Celular {
    // Atributos (Características)
    private final String marca;
    private int bateria;

    //construtor
    Celular(String marca, int bateriaInicial) {
        this.marca = marca;
        this.bateria = bateriaInicial;
    }

    //getter (permite ler a bateria)
    public int getCarga() {
        return this.bateria;
    }

    public String getMarca() {
        return this.marca;
    }

    //setter (permite alterar a bateria com validação/segurança)
    public void recarregar(int carga) {
        if ((carga > 0)&&(this.bateria + carga <= 100)) {
            this.bateria += carga;
            System.out.println("Bateria recebeu carga!");
        } else {
            System.out.println("Bateria NÃO recebeu carga!");
        }
    }
}

class Main{
    // Onde o programa executa
     static void main(String[] args) {
        // Criando o objeto (Instanciação)
        Celular novoCelular = new Celular("Samsung",77);

        novoCelular.recarregar(78);
        System.out.println("marca: "+ novoCelular.getMarca());
        System.out.println("carga atual: " + novoCelular.getCarga());

    }
}

