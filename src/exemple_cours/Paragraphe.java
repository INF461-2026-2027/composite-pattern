// Paragraphe.java (Leaf)
package exemple_cours;

public class Paragraphe extends Texte {
    private String contenu;

    public Paragraphe(String titre, String contenu) {
        super(titre);
        this.contenu = contenu;
    }

    @Override
    public int longueur() {
        return contenu != null ? contenu.length() : 0;
    }
}
