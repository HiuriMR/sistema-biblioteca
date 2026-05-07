package br.com.sistemabiblioteca.biblioteca.main;

import br.com.sistemabiblioteca.biblioteca.core.Biblioteca;
import br.com.sistemabiblioteca.biblioteca.model.*;
import br.com.sistemabiblioteca.biblioteca.observer.Sujeito;

import java.util.ArrayList;
import java.util.List;

public class Main {
    public static void main(String[] args) {

        try{
            Biblioteca biblioteca = new Biblioteca();

            // Criando usuários
            Usuario aluno = new Aluno("Ana");
            Usuario professor = new Professor("Carlos");
            Usuario vip = new UsuarioVIP("Mariana");

            // Criando livros
            Livro  livro1 = new Livro("Dom Casmurro", "Machado de Assis",1899);
            Livro  livro2 = new Livro("O Hobbit", "J.R.R. Tolkien",1937);
            Livro  livro3 = new Livro("1984", "George Orwell",1949);
            Livro  livro4 = new Livro("O Livro Vermelho", "Mao Tsé-Tung",1964);
            Livro  livro5 = new Livro("O Código da Vinci", "Dan Brown",2003);
            // Criando revistas
            Revista  revista1 = new Revista("Super Interessante", 305);
            Revista  revista2 = new Revista("Veja", 1200);
            Revista  revista3 = new Revista("National Geographic", 150);
            Revista  revista4 = new Revista("Quatro Rodas", 750);
            Revista  revista5 = new Revista("Galileu", 220);

            System.out.println(aluno.getNome() + " pode pegar até " + aluno.getLimiteEmprestimos() + " itens.");
            System.out.println(professor.getNome() + " pode pegar até " + professor.getLimiteEmprestimos() + " itens.");
            System.out.println(vip.getNome() + " pode pegar até " + vip.getLimiteEmprestimos() + " itens.");

            //adicionando item na biblioteca
            biblioteca.adicionarItem(livro1);
            biblioteca.adicionarItem(livro2);
            biblioteca.adicionarItem(livro3);
            biblioteca.adicionarItem(livro4);
            biblioteca.adicionarItem(livro5);
            biblioteca.adicionarItem(revista1);
            biblioteca.adicionarItem(revista2);
            biblioteca.adicionarItem(revista3);
            biblioteca.adicionarItem(revista4);
            biblioteca.adicionarItem(revista5);

            //listar itens antes de emprestados
            System.out.println("\nLista de itens da Biblioteca");
            biblioteca.listarItens();

            //lista de itens dos usuarios
            List<Emprestavel> emprestadosAna = new ArrayList<>();
            List<Emprestavel> emprestadosCarlos = new ArrayList<>();
            List<Emprestavel> emprestadosMariana = new ArrayList<>();

            // Inscrevendo usuários para notificações de alguns itens
            livro1.adicionarObservador(vip);
            livro1.adicionarObservador(professor);
            revista2.adicionarObservador(aluno);

            System.out.println("\nAções: ");
            //Ana pegando os itens
            System.out.println("\nAna");
            biblioteca.emprestarItem(aluno, livro1, emprestadosAna);
            biblioteca.emprestarItem(aluno, livro2, emprestadosAna);
            biblioteca.emprestarItem(aluno, revista1, emprestadosAna); // limite atingido
            biblioteca.emprestarItem(aluno, livro4, emprestadosAna); // limite atingido

            //Carlos pegando os itens
            System.out.println("\nCarlos");
            biblioteca.emprestarItem(professor, livro1, emprestadosCarlos); // já emprestado
            biblioteca.emprestarItem(professor, livro2, emprestadosCarlos); // já emprestado
            biblioteca.emprestarItem(professor, livro3, emprestadosCarlos);
            biblioteca.emprestarItem(professor, livro4, emprestadosCarlos); // já emprestado
            biblioteca.emprestarItem(professor, livro5, emprestadosCarlos);
            biblioteca.emprestarItem(professor, revista1, emprestadosCarlos); // já emprestado
            biblioteca.emprestarItem(professor, revista2, emprestadosCarlos);

            //Mariana pegando os itens
            System.out.println("\nMariana");
            biblioteca.emprestarItem(vip, revista3, emprestadosMariana);
            biblioteca.emprestarItem(vip, revista4, emprestadosMariana);
            biblioteca.emprestarItem(vip, revista5, emprestadosMariana);
            biblioteca.emprestarItem(vip, livro3, emprestadosMariana);

            //listar itens depois de emprestados
            System.out.println("\nLista de itens da Biblioteca");
            biblioteca.listarItens();

            // Devoluções
            System.out.println("\n>>> Devoluções:");
            livro1.devolver();   // Deve notificar Ana e Carlos
            revista2.devolver(); // Deve notificar Mariana

            // Listando itens após devoluções
            System.out.println("\n>>> Itens na biblioteca após devoluções:");
            biblioteca.listarItens();

        }catch(IllegalArgumentException e){
            System.out.println(e.getMessage());
        } catch (IllegalAccessException e) {
            throw new RuntimeException(e);
        }
    }


}
