package exemple_modifie;

public class FichierPdf extends ElementSystemeFichier {
    public FichierPdf(String nom) {
        super(nom, "pdf");
    }

    @Override
    public void decrire(String indent) {
        System.out.println(indent + "- [" + type.toUpperCase() + "] " + nom);
    }
}