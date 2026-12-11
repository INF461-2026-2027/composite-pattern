package exemple_modifie;

public class FichierTxt extends ElementSystemeFichier {
    public FichierTxt(String nom) {
        super(nom, "txt");
    }

    @Override
    public void decrire(String indent) {
        System.out.println(indent + "- [" + type.toUpperCase() + "] " + nom);
    }
}