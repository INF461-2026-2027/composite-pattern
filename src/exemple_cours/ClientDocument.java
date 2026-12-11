
package exemple_cours;

public class ClientDocument {
    public static void main(String[] args) {
        Texte p1 = new Paragraphe("Intro", "Bienvenue dans INF461.");
        Texte p2 = new Paragraphe("Conclusion", "Fin du chapitre.");

        Section sousSection = new Section("Sous-partie 1.1", "Apercu : ");
        sousSection.ajout(p1);

        Section document = new Section("Rapport", "Introduction : ");
        document.ajout(sousSection);
        document.ajout(p2);

        System.out.println("Longueur totale du document : " + document.longueur());
    }
}