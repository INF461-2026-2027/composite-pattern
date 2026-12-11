
package exemple_modifie;

import java.util.ArrayList;
import java.util.List;

public class Dossier extends ElementSystemeFichier {
    private List<ElementSystemeFichier> enfants = new ArrayList<>();

    public Dossier(String nom) {
        super(nom, "dossier");
    }

    @Override
    public void decrire(String indent) {
        System.out.println(indent + "+ [" + type.toUpperCase() + "] " + nom);
        for (ElementSystemeFichier enfant : enfants) {
            enfant.decrire(indent + "   ");
        }
    }

    @Override
    public void ajouter(ElementSystemeFichier element) {
        enfants.add(element);
    }

    @Override
    public void supprimer(ElementSystemeFichier element) {
        enfants.remove(element);
    }

    @Override
    public ElementSystemeFichier getElement(int index) {
        return enfants.get(index);
    }
}