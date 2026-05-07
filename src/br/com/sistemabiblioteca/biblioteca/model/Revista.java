package br.com.sistemabiblioteca.biblioteca.model;

import br.com.sistemabiblioteca.biblioteca.observer.Observador;
import br.com.sistemabiblioteca.biblioteca.observer.Sujeito;
import java.util.ArrayList;
import java.util.List;

public class Revista implements Emprestavel, Sujeito {
    private String titulo;
    private int edicao;
    private boolean disponivel;
    private List<Observador> observadores;

    public Revista(String titulo, int edicao) throws IllegalAccessException {
        if (titulo == null || titulo.isBlank()){
            throw new IllegalAccessException("Necessário informar título válido");
        }
        if (edicao <= 0){
            throw new IllegalAccessException("Edição não pode ser negativo e nem zero");
        }
        this.titulo = titulo;
        this.edicao = edicao;
        this.disponivel = true;
        this.observadores = new ArrayList<>();
    }

    @Override
    public boolean emprestar() {
        if (disponivel) {
            disponivel = false;
            return true;
        }
        return false;
    }

    @Override
    public void devolver() {
        disponivel = true;
        //Notifica todos os observadores quando a revista volta a ficar disponível
        notificarObservadores("A revista '" + titulo + "' está disponível novamente!");
    }

    @Override
    public boolean isDisponivel() {
        return disponivel;
    }

    @Override
    public String getTitulo() {
        return titulo + " (Edição " + edicao + ")";
    }

    // Metodos da interface Sujeito (Observer)
    @Override
    public void adicionarObservador(Observador o) {
        observadores.add(o);
    }

    @Override
    public void removerObservador(Observador o) {
        observadores.remove(o);
    }

    @Override
    public void notificarObservadores(String mensagem) {
        for (Observador o : observadores) {
            o.atualizar(mensagem);
        }
    }
}
