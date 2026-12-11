
package exemple_cours;

import java.util.ArrayList;
import java.util.List;

public class Section extends Texte {
    private String preambule;
    private List<Texte> sousSections = new ArrayList<>();

    public Section(String titre, String preambule) {
        super(titre);
        this.preambule = preambule;
    }

    @Override
    public int longueur() {
        int total = preambule != null ? preambule.length() : 0;
        for (Texte element : sousSections) {
            total += element.longueur();
        }
        return total;
    }

    @Override
    public void ajout(Texte txt) {
        sousSections.add(txt);
    }

    @Override
    public void retrait(int index) {
        if (index >= 0 && index < sousSections.size()) {
            sousSections.remove(index);
        }
    }

    @Override
    public Texte getEnfant(int index) {
        return sousSections.get(index);
    }
}