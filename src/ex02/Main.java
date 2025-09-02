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
        turmaED.add(new Aluno(123456, "Selmini", "SI"));

        turmaBD.add(new Aluno(557292, "Gilmar", "SI"));
        turmaBD.add(new Aluno(512345, "Caique", "SI"));
        turmaBD.add(new Aluno(554321, "Vitor", "SI"));
        turmaBD.add(new Aluno(123456, "Belizario", "SI"));
        turmaBD.add(new Aluno(123456, "Selmini", "SI"));

        System.out.println("Turma ED:");
        turmaED.forEach(aluno -> System.out.println(aluno));
        System.out.println("Turma BD:");
        turmaBD.forEach(aluno -> System.out.println(aluno));
    }
}
