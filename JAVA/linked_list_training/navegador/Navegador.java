package training.linked_list_training.navegador;

import java.util.LinkedList;

public class Navegador {
    private String paginaAtual;
    private LinkedList<String> historicoVoltar = new LinkedList<>();
    private LinkedList<String> historicoAvancar = new LinkedList<>();

    public Navegador(String paginaInicial) {
        setPaginaAtual(paginaInicial);
    }

    public void setPaginaAtual(String paginaAtual) {
        if (paginaAtual == null || paginaAtual.trim().isEmpty()) {
            throw new IllegalArgumentException("Página não pode ser vazia ou nula");
        }
        this.paginaAtual = paginaAtual;
    }

    public void acessarPagina(String url) {
        if (url == null || url.trim().isEmpty()) {
            throw new IllegalArgumentException("URL inválida");
        }
        historicoVoltar.addFirst(paginaAtual);
        paginaAtual = url;
        historicoAvancar.clear();
    }

    public void voltarPagina() {
        if (historicoVoltar.isEmpty()) {
            throw new IllegalStateException("Não há páginas anteriores");
        }
        historicoAvancar.addFirst(paginaAtual);
        paginaAtual = historicoVoltar.removeFirst();
    }

    public void avancarPagina() {
        if (historicoAvancar.isEmpty()) {
            throw new IllegalStateException("Não há páginas para avançar");
        }
        historicoVoltar.addFirst(paginaAtual);
        paginaAtual = historicoAvancar.removeFirst();
    }

    public String getPaginaAtual() {
        return paginaAtual;
    }
}