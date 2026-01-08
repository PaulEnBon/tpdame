import java.util.Scanner;

public class Jeu {
    private Plateau plateau = new Plateau();
    private Scanner scanner = new Scanner(System.in);

    public void jouer() {
        while (true) {
            plateau.afficher();
            System.out.print("Joueur " + plateau.getJoueurActuel() +
                    " - x1 y1 x2 y2 (-1 pour quitter) : ");
            int x1 = scanner.nextInt();
            if (x1 == -1) break;
            int y1 = scanner.nextInt();
            int x2 = scanner.nextInt();
            int y2 = scanner.nextInt();

            if (plateau.deplacer(x1, y1, x2, y2)) {
                System.out.println("Coup valide");
                plateau.changerJoueur();
            } else {
                System.out.println("Coup invalide");
            }
        }
    }
}
