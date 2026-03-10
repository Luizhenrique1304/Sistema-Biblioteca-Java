import java.util.ArrayList;

public class Biblioteca {

    ArrayList<Livro> livros = new ArrayList<>();

    public void adicionarLivro(int id, String titulo, String autor, int ano) {
        livros.add(new Livro(id, titulo, autor, ano));
        System.out.println("Livro adicionado com sucesso!");
    }

    public void listarLivros() {
        if (livros.isEmpty()) {
            System.out.println("Nenhum livro cadastrado.");
            return;
        }

        for (int i = 0; i < livros.size(); i++) {

            Livro l = livros.get(i);
            System.out.println("Livro " + (i + 1));
            l.mostrarInfo();
        }
    }

    public void emprestarLivro(int indice) {
        if (indice < 0 || indice >= livros.size()) {
            System.out.println("Livro inválido.");
            return;
        }

        Livro livro = livros.get(indice);

        if (!livro.emprestado) {
            livro.emprestado = true;
            System.out.println("Livro emprestado com sucesso!");
        } else {
            System.out.println("Esse livro já esta emprestado.");
        }
    }

    public void excluirLivro(int indice) {

        if (indice < 0 || indice >= livros.size()) {
            System.out.println("Livro inválido.");
            return;
        }

        livros.remove(indice);
        System.out.println("Livro removido da biblioteca");
    }

    public void devolverLivro(int indice) {
        if (indice < 0 || indice >= livros.size()) {
            System.out.println("Livro inválido.");
            return;
        }

        Livro livro = livros.get(indice);

        if (livro.emprestado) {
            livro.emprestado = false;
            System.out.println("Livro devolvido!");
        } else {
            System.out.println("Esse livro não estava emprestado.");
        }
    }
}