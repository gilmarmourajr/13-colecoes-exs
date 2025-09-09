package ex03;

import java.util.*;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String frase;
        Map<Character, Integer> contador = new HashMap<>();

        System.out.print("Digite uma frase: ");
        frase = sc.nextLine();

        for(char c : frase.toLowerCase().toCharArray()) {
            if(Character.isLetter(c)) {
                // int valor = contador.get(c);
                contador.put(c, contador.getOrDefault(c, 0)+1);
            }
        }

        // impressão em ordem alfabética
        Set<Character> chave = contador.keySet();
        TreeSet<Character> arvore = new TreeSet(chave);
        for(char c : arvore) {
            System.out.println(c + " -> " + contador.get(c));
        }
    }
}
