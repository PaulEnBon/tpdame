public class Piece {
    private int x;
    private int y;
    private String couleur;

    public Piece(int x, int y, String couleur) {
        this.x = x;
        this.y = y;
        this.couleur = couleur;
    }

    public int getX() { return x; }
    public int getY() { return y; }
    public String getCouleur() { return couleur; }

    public void setX(int x) { this.x = x; }
    public void setY(int y) { this.y = y; }
    public void setCouleur(String couleur) { this.couleur = couleur; }

    public String afficher() {
        if (couleur.equals("NOIR")) return "●";
        return "○";
    }
}
