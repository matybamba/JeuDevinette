import java.util.Scanner;
import java.util.Random;

public class Main {
    public static void main(String[] args) {
        Random random = new Random();
        int nombreSecret = random.nextInt(100) + 1;

        Scanner clavier = new Scanner(System.in);

        int essaisMax = 10;
        int essais = 0;
        boolean trouver = false;

        System.out.println("Bienvenue dans le jeu !");

        System.out.println("Devinez le nombre entre 1 et 100. Vous avez " + essaisMax + " essais.");

        while (essais < essaisMax && !trouver) {
            System.out.print("Entrez votre nombre : ");
            int proposition = clavier.nextInt();
            essais++;

            if (proposition == nombreSecret) {
                System.out.println("Bravo ! Vous avez trouvé le nombre en " + essais + " essais.");
                trouver = true;
            } else if (proposition < nombreSecret) {
                System.out.println("Le nombre secret est plus grand.");
            } else {
                System.out.println("Le nombre secret est plus petit.");
            }
        }

        if (!trouver) {
            System.out.println("Désolé, vous avez utilisé vos " + essaisMax + " essais.");
            System.out.println("Le nombre secret était : " + nombreSecret);
        }

        clavier.close();
    }
}
