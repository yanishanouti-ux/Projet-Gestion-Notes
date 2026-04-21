import java.util.ArrayList;

public class Main {

    public static void main(String[] args) {

        String chemin = "src/notes.csv";

        ArrayList<Etudiant> liste = GestionFichier.lireFichierCSV(chemin);

        // TRI par moyenne (du plus grand au plus petit)
        liste.sort((e1, e2) -> Double.compare(e2.calculerMoyenne(), e1.calculerMoyenne()));

        if (liste.isEmpty()) {
            System.out.println("Aucun étudiant trouvé !");
        } else {
            System.out.println("Liste des étudiants triés :");

            for (Etudiant e : liste) {
                e.afficher();
            }
        }

        // Sauvegarde dans fichier
        Sauvegarde.enregistrer(liste);
    }
}