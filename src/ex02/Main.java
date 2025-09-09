package ex02;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

public class Main {
    public static void main(String[] args) {
        Set<Aluno> turmaED = new HashSet<>();
        Set<Aluno> turmaBD = new HashSet<>();

        turmaED.add(new Aluno(557292, "Gilmar", "SI"));
        turmaED.add(new Aluno(557292, "Gilmar", "SI"));
        turmaED.add(new Aluno(555933, "Fernando", "SI"));
        turmaED.add(new Aluno(555555, "Eduardo", "SI"));
        turmaED.add(new Aluno(123456, "Reinaldo", "SI"));

        turmaBD.add(new Aluno(557292, "Gilmar", "SI"));
        turmaBD.add(new Aluno(512345, "Caique", "SI"));
        turmaBD.add(new Aluno(554321, "Vitor", "SI"));
        turmaBD.add(new Aluno(123456, "Belizario", "SI"));

        // listagem dos alunos por disciplina
        System.out.println("Turma ED:");
        turmaED.forEach(System.out::println);
        System.out.println("\nTurma BD:");
        turmaBD.forEach(System.out::println);

        // listagem de todos os alunos matriculados
       /* System.out.println("\nLista de todos os alunos matriculados");
        Set<Aluno> uniao = new HashSet<>(turmaBD);
        uniao.addAll(turmaED);
        uniao.forEach(aluno -> System.out.println(aluno)); */

        // listagem dos alunos somente em BD
        System.out.println("\nLista dos alunos matriculados somente em banco de dados");
        Set<Aluno> soBD = new HashSet<>(turmaBD);
        soBD.removeAll(turmaED);
        soBD.forEach(System.out::println);

        // listagem dos alunos que estão matriculados nas duas disciplinas
        System.out.println("\nLista dos alunos matriculados nas duas disciplinas");
        Set<Aluno> nasDuas = new HashSet<>(turmaBD);
        nasDuas.retainAll(turmaED);
        //nasDuas.forEach((aluno -> System.out.println(aluno)));
        nasDuas.forEach(System.out::println);
    }
}
