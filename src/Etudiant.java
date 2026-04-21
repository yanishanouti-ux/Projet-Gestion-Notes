public class Etudiant {

    private int id;
    private String nom;
    private double note1;
    private double note2;
    private double note3;

    public Etudiant(int id, String nom, double note1, double note2, double note3) {
        this.id = id;
        this.nom = nom;
        this.note1 = note1;
        this.note2 = note2;
        this.note3 = note3;
    }

    public int getId() {
        return id;
    }

    public String getNom() {
        return nom;
    }

    public double calculerMoyenne() {
        return (note1 + note2 + note3) / 3;
    }

    public void afficher() {
        System.out.printf("ID: %d | Nom: %s | Moyenne: %.2f%n", id, nom, calculerMoyenne());
    }
}