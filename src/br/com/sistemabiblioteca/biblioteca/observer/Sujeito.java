package br.com.sistemabiblioteca.biblioteca.observer;

public interface Sujeito {
    void adicionarObservador(Observador o);
    void removerObservador(Observador o);
    void notificarObservadores(String mensagem);
}
