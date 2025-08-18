package exercicio30;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/*
 * Agrupando Alunos por Nota: Tendo uma List<Aluno> (onde Aluno tem nome e nota), 
 * crie um Map<String, List<Aluno>> que agrupe os alunos por faixa de nota: "Aprovados" 
 * (nota >= 7), "Recuperação" (nota >= 5 e < 7) e "Reprovados" (nota < 5).
 */
public class Exercicio30 {
    public static void main(String[] args) {
        List<Aluno> alunos = new ArrayList<>();
        alunos.add(new Aluno("Alice", 8.0));
        alunos.add(new Aluno("Sara", 6.0));
        alunos.add(new Aluno("Carlos", 4.0));
        alunos.add(new Aluno("David", 7.0));
        alunos.add(new Aluno("Pablo", 5.0));

        Map<String, List<Aluno>> grupoAlunos = new HashMap<>();
        
        grupoAlunos.put("Recuperação", new ArrayList<>());
        grupoAlunos.put("Reprovados", new ArrayList<>());

        for (Aluno aluno : alunos) {
            if (aluno.getNota() >= 7) {
                grupoAlunos.get("Aprovados").add(aluno);
            } else if (aluno.getNota() < 5) {
                grupoAlunos.get("Reprovados").add(aluno);
            } else {
                grupoAlunos.get("Recuperação").add(aluno);
            }
        }

        // Exibindo os alunos agrupados
        grupoAlunos.forEach( (categoria, alunosLista) -> {
            System.out.println(categoria + ":");
            for (Aluno aluno : alunosLista) {
                System.out.println("  " + aluno.getNome() + ": " + aluno.getNota());
            }
        });
    }
}
