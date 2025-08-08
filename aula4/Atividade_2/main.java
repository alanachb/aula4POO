public class Main {
    public static void main(String[] args) {
        Aluno aluno = new Aluno("João");

        System.out.println("Nome: " + aluno.getNome());
        System.out.println("Nota inicial: " + aluno.consultarNota());

        aluno.adicionarNota(7);
        System.out.println("Nota após adicionar 7: " + aluno.consultarNota());

        aluno.adicionarNota(5);
        System.out.println("Nota após tentar adicionar 5: " + aluno.consultarNota());

        aluno.retirarNota(3);
        System.out.println("Nota após retirar 3: " + aluno.consultarNota());

        aluno.retirarNota(10);
        System.out.println("Nota após tentar retirar 10: " + aluno.consultarNota());

        aluno.adicionarNota(-1);
        System.out.println("Nota após tentar adicionar -1: " + aluno.consultarNota());
    }
}