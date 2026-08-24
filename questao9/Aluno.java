import java.util.Scanner;

public class Aluno {

    private String nome;
    private int idade;
    private double mediaFinal;

    public Aluno(String nome, int idade, double mediaFinal) {
        this.nome = nome;
        this.idade = idade;
        this.mediaFinal = mediaFinal;
    }

    public String getNome() {
        return nome;
    }

    public int getIdade() {
        return idade;
    }

    public double getMediaFinal() {
        return mediaFinal;
    }

    @Override
    public String toString() {
        return "Nome: " + nome +
        " | Idade: " + idade +
            " | Média final: " + mediaFinal;
    }
}