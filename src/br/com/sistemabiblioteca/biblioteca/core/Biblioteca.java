package br.com.sistemabiblioteca.biblioteca.core;

import br.com.sistemabiblioteca.biblioteca.model.Emprestavel;
import br.com.sistemabiblioteca.biblioteca.model.Usuario;

import java.util.ArrayList;
import java.util.List;

public class Biblioteca  {
    private List<Emprestavel> itens;
    private List<Usuario> usuarios;

    public Biblioteca() {
        this.itens = new ArrayList<>();
        this.usuarios = new ArrayList<>();
    }

    public void adicionarItem(Emprestavel item) {
        itens.add(item);
    }

    public void registrarUsuario(Usuario usuario) {
        usuarios.add(usuario);
    }

    public void listarItens() {
        for (Emprestavel item : itens) {
            String status = item.isDisponivel() ? "Disponível" : "Emprestado";
            System.out.println(item.getTitulo() + " - " + status);
        }
    }

    public void emprestarItem(Usuario usuario, Emprestavel item, List<Emprestavel> emprestados) {
        if (emprestados.size() < usuario.getLimiteEmprestimos()) {
            if (item.emprestar()) {
                emprestados.add(item);
                System.out.println(usuario.getNome() + " pegou: " + item.getTitulo());
            } else {
                System.out.println(usuario.getNome() + " tentou pegar o livro: " + item.getTitulo() +
                        " porém ele não está disponível.");
            }
        } else {
            System.out.println(usuario.getNome() + " atingiu o limite de empréstimos.");
        }
    }
}
