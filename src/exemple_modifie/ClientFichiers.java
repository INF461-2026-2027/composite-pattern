
package exemple_modifie;

public class ClientFichiers {
    public static void main(String[] args) {
        Dossier racine = new Dossier("racine");
        Dossier cours = new Dossier("INF461");

        ElementSystemeFichier support = new FichierPdf("support_cours.pdf");
        ElementSystemeFichier notes = new FichierTxt("notes.txt");
        ElementSystemeFichier readme = new FichierTxt("lisezmoi.txt");

        cours.ajouter(support);
        cours.ajouter(notes);

        racine.ajouter(cours);
        racine.ajouter(readme);

        racine.decrire("");
        System.out.println("2e element de INF461 : " + cours.getElement(1).getNom());
    }
}