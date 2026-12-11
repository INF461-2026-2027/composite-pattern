
package exemple_modifie;

public abstract class ElementSystemeFichier {
    protected String nom;
    protected String type;

    public ElementSystemeFichier(String nom, String type) {
        this.nom = nom;
        this.type = type;
    }

    public String getNom() {
        return nom;
    }

    public String getType() {
        return type;
    }

    public abstract void decrire(String indent);

    public void ajouter(ElementSystemeFichier element) {
        throw new UnsupportedOperationException("Impossible d'ajouter un element a un fichier.");
    }

    public void supprimer(ElementSystemeFichier element) {
        throw new UnsupportedOperationException("Impossible de supprimer un element d'un fichier.");
    }

    public ElementSystemeFichier getElement(int index) {
        throw new UnsupportedOperationException("Un fichier ne contient pas d'elements.");
    }
}