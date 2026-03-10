public class Livro {

    int id;
    String titulo;
    String autor;
    int ano;
    boolean emprestado;

    public Livro(int id, String titulo, String autor, int ano) {
        this.id = id;
        this.titulo = titulo;
        this.autor = autor;
        this.ano = ano;
        this.emprestado = false;
    }

    public void mostrarInfo() {
        System.out.println("ID: " + id);
        System.out.println("Título: " + titulo);
        System.out.println("Autor: " + autor);
        System.out.println("Ano: " + ano);
        System.out.println("Status: " + (emprestado ? "Emprestado" : "Disponivel"));
    }
}