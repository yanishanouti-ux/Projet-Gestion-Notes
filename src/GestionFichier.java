import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.util.ArrayList;

public class GestionFichier {

    public static ArrayList<Etudiant> lireFichierCSV(String cheminFichier) {

        ArrayList<Etudiant> listeEtudiants = new ArrayList<>();

        try {
            BufferedReader br = new BufferedReader(new FileReader(cheminFichier));
            String ligne;

            br.readLine(); // ignorer header

            while ((ligne = br.readLine()) != null) {
                String[] parties = ligne.split(",");

                int id = Integer.parseInt(parties[0]);
                String nom = parties[1];
                double note1 = Double.parseDouble(parties[2]);
                double note2 = Double.parseDouble(parties[3]);
                double note3 = Double.parseDouble(parties[4]);

                Etudiant e = new Etudiant(id, nom, note1, note2, note3);
                listeEtudiants.add(e);
            }

            br.close();

        } catch (IOException e) {
            System.out.println("Erreur de lecture du fichier !");
        } catch (NumberFormatException e) {
            System.out.println("Erreur de format !");
        }

        return listeEtudiants;
    }
}