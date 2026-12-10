package aula006;

public class ControleRemoto implements Controlador {
    // atributos
    private int volume;
    private boolean ligado;
    private boolean tocando;

    // metodos especiais
    public ControleRemoto(){
        this.volume = 50;
        this.ligado = false;
        this.tocando = false;
    }

    //getters
    private int getvolume(){
        return this.volume;
    }

    private boolean getligado(){
        return this.ligado;
    }

    private boolean gettocando(){
        return this.tocando;
    }

    //setters
    private void setvolume(int volume){
        this.volume = volume;
    }

    private void setligado(boolean ligado){
        this.ligado = ligado;
    }

    private void settocando(boolean tocando){
        this.tocando = tocando;
    }

    // sobrescrevendo metodos
    @Override
    public void ligar() {
        this.setligado(true);
    }
    @Override
    public void desligar() {
        this.setligado(false);
    }

    @Override
    public void abrirMenu() {
        System.out.println("--menu--");
        System.out.println("ligado: " + this.getligado());
        System.out.println("tocando: " + this.gettocando());
        System.out.print("volume: " + this.getvolume());
        for (int numVol = 0; numVol <= getvolume(); numVol += 10) {
            System.out.print("|");
        }
        System.out.println();
    }
    @Override
    public void fecharMenu() {
        System.out.println("Fechando Menu...");
    }


    @Override
    public void maisVolume() {
        if (this.getligado()) {
            this.setvolume(getvolume() + 5);
        }
    }

    @Override
    public void menosVolume() {
        if (this.getligado()) {
            this.setvolume(getvolume() - 5);
        }
    }

    @Override
    public void ligarMudo() {
        if (this.getligado() && this.getvolume() > 0) {
            this.setvolume(0);
        }
    }

    @Override
    public void desligarMudo() {
        if (this.getligado() && this.getvolume() == 0) {
            this.setvolume(50);
        }
    }

    @Override
    public void play() {
        if (this.getligado() && !this.gettocando()) {
            this.settocando(true);
        }
    }

    @Override
    public void pause() {
        if (this.getligado() && this.gettocando()) {
            this.settocando(false);
        }
    }
}
