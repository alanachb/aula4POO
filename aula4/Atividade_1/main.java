public class Main {
    public static void main(String[] args) {
        Livro livro = new Livro();

        livro.setTitulo("Java para Iniciantes");
        livro.setAutor("Maria Silva");
        livro.setAno(2023);

        System.out.println("Título: " + livro.getTitulo());
        System.out.println("Autor: " + livro.getAutor());
        System.out.println("Ano: " + livro.getAno());

        livro.setAno(-5); 
        System.out.println("Ano após tentar setar negativo: " + livro.getAno());
    }}