import java.io.BufferedWriter;
import java.io.FileWriter;
import java.io.IOException;
import java.util.ArrayList;

public class Sauvegarde {

    public static void enregistrer(ArrayList<Etudiant> liste) {

        try {
            BufferedWriter bw = new BufferedWriter(new FileWriter("resultats.csv", false));

            bw.write("id,nom,moyenne");
            bw.newLine();

            for (int i = 0; i < liste.size(); i++) {
                Etudiant e = liste.get(i);

                bw.write(e.getId() + "," + e.getNom() + "," + String.format("%.2f", e.calculerMoyenne()));
                bw.newLine();
            }

            bw.close();

            System.out.println("Total sauvegardé : " + liste.size());

        } catch (IOException e) {
            System.out.println("Erreur lors de la sauvegarde !");
            System.out.println(e.getMessage());
        }
    }
}