package br.com.sistemabiblioteca.biblioteca.model;

import br.com.sistemabiblioteca.biblioteca.observer.Observador;
import br.com.sistemabiblioteca.biblioteca.observer.Sujeito;

import java.util.ArrayList;
import java.util.List;

public class Livro implements Emprestavel, Sujeito {
    private String titulo;
    private String autor;
    private int ano;
    private boolean disponivel;
    private List<Observador> observadores;

    public Livro(String titulo, String autor, int ano) throws IllegalAccessException {
        if (titulo == null || autor == null){
            throw new IllegalAccessException("Necessário informar título e autor");
        }
        if (ano <= 0){
            throw new IllegalAccessException("Ano não pode ser negativo e nem zero");
        }
        this.titulo = titulo;
        this.autor = autor;
        this.ano = ano;
        this.disponivel = true;
        this.observadores = new ArrayList<>();
    }

    @Override
    public String getTitulo() {
        return titulo;
    }

    public String getAutor(){
        return autor;
    }

    public int getAno(){
        return ano;
    }

    @Override
    public boolean isDisponivel(){
        return disponivel;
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
        notificarObservadores("O livro '" + titulo + "' está disponível novamente!");

    }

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
