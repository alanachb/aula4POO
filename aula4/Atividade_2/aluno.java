public class Aluno {
    private String nome;
    private double nota;

    public Aluno(String nome) {
        this.nome = nome;
        this.nota = 0;
    }

    public void adicionarNota(double valor) {
        if (valor > 0 && valor + this.nota <= 10) {
            this.nota += valor;
        } else {
            System.out.println("Erro: Valor inválido para adicionar nota.");
        }
    }

    public void retirarNota(double valor) {
        if (valor > 0 && this.nota - valor >= 0) {
            this.nota -= valor;
        } else {
            System.out.println("Erro: Valor inválido para retirar nota.");
        }
    }

    public double consultarNota() {
        return this.nota;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }
}