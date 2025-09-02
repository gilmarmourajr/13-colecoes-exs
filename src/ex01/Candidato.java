package ex01;

public class Candidato {
    private double nota;
    private int anosExperiencia;
    private String nome;

    public Candidato(double nota, int anosExperiencia, String nome) {
        this.nota = nota;
        this.anosExperiencia = anosExperiencia;
        this.nome = nome;
    }

    @Override
    public String toString() {
        return String.format("Nome: %s | Nota técnica: %.2f | Anos de experiência: %d", nome, nota, anosExperiencia);
    }

    public double getNota() {
        return nota;
    }

    public int getAnosExperiencia() {
        return anosExperiencia;
    }

    public String getNome() {
        return nome;
    }
}
