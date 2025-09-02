package ex01;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;

public class Main {
    public static void main(String[] args) {

        List<Candidato> lista = new ArrayList<>();
        lista.add(new Candidato(7, 6, "Vitor"));
        lista.add(new Candidato(4, 2, "Zum"));
        lista.add(new Candidato(9.2, 3, "Gilmar"));
        lista.add(new Candidato(2, 3, "Fernando"));
        lista.add(new Candidato(8, 10, "Caique"));
        lista.add(new Candidato(7, 20, "Selmini"));
        lista.add(new Candidato(9.2, 3, "A"));
        lista.add(new Candidato(4, 2, "Abb"));
        lista.add(new Candidato(1, 3, "Eduardo"));
        lista.add(new Candidato(9.2, 50, "Iuiu"));

        // critério de ordenação
        Comparator<Candidato> criterio =
                Comparator.comparing(Candidato::getNota)
                        .thenComparing(Candidato::getAnosExperiencia).reversed()
                        .thenComparing(Candidato::getNome);

        // aplica o critério de ordenação na lista
        lista.sort(criterio);

        //impressão da lista
        lista.forEach(c -> System.out.println(c));

    }


}