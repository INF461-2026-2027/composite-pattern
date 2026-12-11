package exemple_cours;

public abstract class Texte {
    protected String titre;

    public Texte(String titre) {
        this.titre = titre;
    }

    public abstract int longueur();

    public void ajout(Texte txt) {
        throw new UnsupportedOperationException("Operation non supportee sur un element feuille.");
    }

    public void retrait(int index) {
        throw new UnsupportedOperationException("Operation non supportee sur un element feuille.");
    }

    public Texte getEnfant(int index) {
        throw new UnsupportedOperationException("Operation non supportee sur un element feuille.");
    }
}