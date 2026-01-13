package esercizio1;

import java.util.HashSet;
import java.util.Scanner;
import java.util.Set;

public class Esercizio1 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.println("Inserisci un numero di parole: ");
        int num = Integer.parseInt(scanner.nextLine());


        //Creazione dell'array
        Set<String> paroleDiverse = new HashSet<>();
        Set<String> paroleDoppie = new HashSet<>();

        for (int i=0; i<num; i++) {
            System.out.println("Inserisci una parola");
            String parola = scanner.nextLine();

            if (paroleDiverse.contains(parola)) {
                paroleDoppie.add(parola);
            } else {
                paroleDiverse.add(parola);
            }
        }

        //Stampa le parole doppie
        System.out.println("Le parole doppie sono: ");
        for(String doppie : paroleDoppie){
            System.out.println(doppie);
        }

        //Stampa il numero delle parole diverse
        System.out.println("Il numero delle parole diverse sono: " +paroleDiverse.size());

        //Stampa l'elenco delle parole diverse
        System.out.println("Elenco delle parole diverse: ");
        System.out.println(paroleDiverse);
    }

}
