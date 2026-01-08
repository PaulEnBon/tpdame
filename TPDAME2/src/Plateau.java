public class Plateau {
    private Piece[][] cases = new Piece[8][8];
    private String joueurActuel = "NOIR";

    public Plateau() {
        initialiser();
    }

    public void initialiser() {
        cases[2][1] = new Piece(1, 2, "NOIR");
        cases[2][3] = new Piece(3, 2, "NOIR");
        cases[2][5] = new Piece(5, 2, "NOIR");
        cases[2][7] = new Piece(7, 2, "NOIR");

        cases[5][0] = new Piece(0, 5, "BLANC");
        cases[5][2] = new Piece(2, 5, "BLANC");
        cases[5][4] = new Piece(4, 5, "BLANC");
        cases[5][6] = new Piece(6, 5, "BLANC");
    }

    public void afficher() {
        System.out.println(" a b c d e f g h");
        for (int y = 7; y >= 0; y--) {
            System.out.print((y + 1) + " ");
            for (int x = 0; x < 8; x++) {
                if (cases[y][x] == null) System.out.print(". ");
                else System.out.print(cases[y][x].afficher() + " ");
            }
            System.out.println();
        }
    }

    public Piece getPieceAt(int x, int y) {
        return cases[y][x];
    }

    public boolean estDeplacementSimpleValide(int x1, int y1, int x2, int y2) {
        if (x2 < 0 || x2 > 7 || y2 < 0 || y2 > 7) return false;
        Piece p = cases[y1][x1];
        if (p == null) return false;
        if (!p.getCouleur().equals(joueurActuel)) return false;
        if (cases[y2][x2] != null) return false;
        if (Math.abs(x2 - x1) != 1 || Math.abs(y2 - y1) != 1) return false;

        if (p.getCouleur().equals("NOIR") && y2 != y1 + 1) return false;
        if (p.getCouleur().equals("BLANC") && y2 != y1 - 1) return false;

        return true;
    }

    public boolean deplacer(int x1, int y1, int x2, int y2) {
        if (!estDeplacementSimpleValide(x1, y1, x2, y2)) return false;

        Piece p = cases[y1][x1];
        cases[y1][x1] = null;
        cases[y2][x2] = p;
        p.setX(x2);
        p.setY(y2);
        return true;
    }

    public String getJoueurActuel() {
        return joueurActuel;
    }

    public void changerJoueur() {
        joueurActuel = joueurActuel.equals("NOIR") ? "BLANC" : "NOIR";
    }
}
