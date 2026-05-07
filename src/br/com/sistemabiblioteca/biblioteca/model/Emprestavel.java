package br.com.sistemabiblioteca.biblioteca.model;

public interface Emprestavel {
    boolean emprestar();
    void devolver();
    boolean isDisponivel();
    String getTitulo();
}
