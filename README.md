# 📚 Sistema de Biblioteca em Java

Este projeto é um exemplo didático de **programação orientada a objetos (OOP)** em Java, aplicando os principais conceitos:
- Abstração
- Encapsulamento
- Herança
- Polimorfismo
- Padrões de projeto (Strategy e Observer)

O sistema simula uma biblioteca onde usuários podem emprestar e devolver itens (livros, revistas, etc.), com regras diferentes de empréstimo e notificações automáticas.

---

## 🚀 Funcionalidades
- Cadastro de usuários (Aluno, Professor, VIP)
- Cadastro de itens emprestáveis (Livro, Revista)
- Regras de empréstimo configuráveis via **Strategy Pattern**
- Notificações automáticas de disponibilidade via **Observer Pattern**
- Estrutura modular com pacotes organizados

---

## 📂 Estrutura de Pacotes
```text 
src/
└── br/com/seuprojeto/biblioteca/
            ├── main/        → Ponto de entrada (Main.java)
            ├── model/       → Entidades e contratos (Usuario, Livro, Revista, Emprestavel)
            ├── strategy/    → Estratégias de empréstimo (Aluno, Professor, VIP)
            ├── observer/    → Interfaces do padrão Observer (Observador, Sujeito)
            └── core/        → Lógica central da biblioteca (Biblioteca.java)

```
---

## 🧩 Diagrama UML (simplificado)

```text
                +------------------+
                |   Usuario (abs)  |
                +------------------+
                | - nome           |
                | - estrategia     |
                +------------------+
                | + getNome()      |
                | + getLimite()    |
                | + atualizar()    |
                +------------------+
                   ^       ^       ^
                   |       |       |
        +----------+       |       +-----------+
        |                  |                   |
+---------------+   +---------------+   +---------------+
|    Aluno      |   |  Professor    |   |   UsuarioVIP  |
+---------------+   +---------------+   +---------------+
| EstrategiaAluno|  | EstrategiaProf|   | EstrategiaVIP |
+---------------+   +---------------+   +---------------+

+------------------+        +------------------+
|   Emprestavel    |<-------|      Livro       |
+------------------+        +------------------+
| + emprestar()    |        | - titulo         |
| + devolver()     |        | - autor          |
| + isDisponivel() |        | - disponivel     |
+------------------+        +------------------+
                           implements Sujeito
                           notifica Observador

+------------------+
|   Biblioteca     |
+------------------+
| - itens          |
| - usuarios       |
+------------------+
| + adicionarItem()|
| + registrarUser()|
| + emprestarItem()|
+------------------+
```
---

## 🛠️ Como rodar

1. Clone o repositório:
   ```bash
   git clone https://github.com/HiuriMR/sistema-biblioteca.git

2. Clone o repositório:
    ```bash
   cd sistema-biblioteca

3. Compile os arquivos Java:
    ```bash
   javac src/br/com/sistemabiblioteca/biblioteca/**/*.java

4. Execute o programa:
    ```bash
   java br.com.sistemabiblioteca.biblioteca.main.Main

--- 

## 📌 Exemplo de saída 
```text
Ana pode pegar até 3 itens.
Carlos pode pegar até 5 itens.
Mariana pode pegar até 10 itens.

Lista de itens da Biblioteca
Dom Casmurro - Disponível
O Hobbit - Disponível
1984 - Disponível
O Livro Vermelho - Disponível
O Código da Vinci - Disponível
Super Interessante (Edição 305) - Disponível
Veja (Edição 1200) - Disponível
National Geographic (Edição 150) - Disponível
Quatro Rodas (Edição 750) - Disponível
Galileu (Edição 220) - Disponível

Ações:

Ana
Ana pegou: Dom Casmurro
Ana pegou: O Hobbit
Ana pegou: Super Interessante (Edição 305)
Ana atingiu o limite de empréstimos.

Carlos
Carlos tentou pegar o livro: Dom Casmurro porém ele não está disponível.
Carlos tentou pegar o livro: O Hobbit porém ele não está disponível.
Carlos pegou: 1984
Carlos pegou: O Livro Vermelho
Carlos pegou: O Código da Vinci
Carlos tentou pegar o livro: Super Interessante (Edição 305) porém ele não está disponível.
Carlos pegou: Veja (Edição 1200)

Mariana
Mariana pegou: National Geographic (Edição 150)
Mariana pegou: Quatro Rodas (Edição 750)
Mariana pegou: Galileu (Edição 220)
Mariana tentou pegar o livro: 1984 porém ele não está disponível.

Lista de itens da Biblioteca
Dom Casmurro - Emprestado
O Hobbit - Emprestado
1984 - Emprestado
O Livro Vermelho - Emprestado
O Código da Vinci - Emprestado
Super Interessante (Edição 305) - Emprestado
Veja (Edição 1200) - Emprestado
National Geographic (Edição 150) - Emprestado
Quatro Rodas (Edição 750) - Emprestado
Galileu (Edição 220) - Emprestado

>>> Devoluções:
Notificação para Mariana: O livro 'Dom Casmurro' está disponível novamente!
Notificação para Carlos: O livro 'Dom Casmurro' está disponível novamente!
Notificação para Ana: A revista 'Veja' está disponível novamente!

>>> Itens na biblioteca após devoluções:
Dom Casmurro - Disponível
O Hobbit - Emprestado
1984 - Emprestado
O Livro Vermelho - Emprestado
O Código da Vinci - Emprestado
Super Interessante (Edição 305) - Emprestado
Veja (Edição 1200) - Disponível
National Geographic (Edição 150) - Emprestado
Quatro Rodas (Edição 750) - Emprestado
Galileu (Edição 220) - Emprestado
```
---

## 🎯 Objetivo 
Este projeto foi criado para fins de estudo e demonstração dos conceitos de Orientação a Objetos em Java.
Ele pode ser expandido com novas entidades (DVDs, periódicos), regras de negócio (multas, prazos) e outros padrões de projeto.

---

## 📄 Licença

Este projeto está sob a licença MIT. Sinta-se livre para usar, modificar e compartilhar.