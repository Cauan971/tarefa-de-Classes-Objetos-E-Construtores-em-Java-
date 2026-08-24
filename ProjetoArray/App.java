import java.util.ArrayList;
public class App {
    public static void main(String[] args) {
        
Aluno aluno1 = new Aluno("Lohanny", "Direito", "12345", new double[]{8.5});

Aluno aluno2 = new Aluno("Anny", "Engenharia", "67890", new double[]{9.0});

Aluno aluno3 = new Aluno("Ru", "Bio Medicina", "54321", new double[]{7.5});

            ArrayList<Aluno> alunos = new ArrayList<>();
            alunos.add(aluno1);
            alunos.add(aluno2);
            alunos.add(aluno3);

            for (Aluno a:alunos){
                System.out.println(a);
            }
}}