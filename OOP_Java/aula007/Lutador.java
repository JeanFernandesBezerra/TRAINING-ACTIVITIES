package aula007;

public class Lutador {
    // ATRIBUTOS
    private String nome;
    private String nacionalidade;
    private int idade;
    private float altura;
    private float peso;
    private String categoria;
    private int vitorias;
    private int derrotas;
    private int empates;

    // METODOS
    public void apresentar(){
        System.out.println("Nome: " + this.getnome());
        System.out.println("Origem: " + this.getnacionalidade());
        System.out.println("Idade: " + this.getidade());
        System.out.println("Altura: " + this.getaltura());
        System.out.println("Peso: " + this.getpeso());
        System.out.println("vitoria: " + this.getvitorias());
        System.out.println("Derrota: " + this.getderrotas());
        System.out.println("Empate: " + this.getempates());
    }

    public void status(){

    }

    public void ganharLuta(){
        this.setvitorias(this.getvitorias()+1);
    }

    public void perderLuta(){
        this.setderrotas(this.getderrotas()+1);
    }

    public void empatarLuta(){
        this.setempates(this.getempates()+1);
    }

    // CONSTRUTOR
    public Lutador(String nome,
                        String nacionalidade,
                        int idade,
                        float altura,
                        float peso,
                        int vitorias,
                        int derrotas,
                        int empates)
    {
        this.nome = nome;
        this.nacionalidade = nacionalidade;
        this.idade = idade;
        this.altura = altura;
        this.peso = peso;
        this.vitorias = vitorias;
        this.derrotas = derrotas;
        this.empates = empates;
    }

    // METODOS ESPEICAIS
    // GETTERS
    public String getnome(){
        return this.nome;
    }

    public float getpeso(){
        return this.peso;
    }

    public float getaltura(){
        return this.altura;
    }

    public int getidade(){
        return this.idade;
    }

    public String getnacionalidade(){
        return this.nacionalidade = nacionalidade;
    }

    public int getvitorias(){
        return this.vitorias;
    }

    public int getderrotas(){
        return this.derrotas;
    }

    public int getempates(){
        return this.empates;
    }

    public String getcategoria(){
        return this.categoria;
    }

    // SETTERS

    private void setcategoria(String categoria){
        if (peso < 52.2){
            categoria = "inválido";
        }
        else if (peso <= 70.3){
            categoria = "Leve";
        }
        else if (peso <= 83.9){
            categoria = "médio";
        }
        else if (peso <= 120.2){
            categoria = "Pesado";
        }
        else{
            categoria = "inválido";
        }
    }

    public void setnome(String nome){
        this.nome = nome;
    }

    public void setpeso(float peso){
        this.peso = peso;
        this.setcategoria(getcategoria());
    }

    public void setnacionalidade(String nacionalidade){
        this.nacionalidade = nacionalidade;
    }

    public void setidade(int idade){
        this.idade = idade;
    }

    public void setaltura(float altura){
        this.altura = altura;
    }

    public void setvitorias(int vitorias){
        this.vitorias = vitorias;
    }

    public void setderrotas(int derrotas){
        this.derrotas = derrotas;
    }
    public void setempates(int empates){
        this.empates = empates;
    }

}
