
abstract class Personne {
    protected String nom;
    protected String prenom;
    protected String rue;
    protected String ville;
    protected static int nbPersonnes = 0;
    public Personne(String nom, String prenom, String rue, String ville) {
        this.nom = nom;
        this.prenom = prenom;
        this.rue = rue;
        this.ville = ville;
        nbPersonnes++;
    }
    public String toString() {
        return nom + " " + prenom + ", " + rue + " " + ville;
    }
    public abstract void ecrirePersonne();
    public static void nbPersonnes() {
        System.out.println("Nombre total de personnes : " + nbPersonnes);
        System.out.println("Secretaires : " + Secretaire.nbSecretaires());
        System.out.println("Enseignants : " + Enseignant.nbEnseignants());
        System.out.println("Etudiants   : " + Etudiant.nbEtudiants());
    }
    public void modifierPersonne(String rue, String ville) {
        this.rue = rue;
        this.ville = ville;
        ecrirePersonne();
    }
}

class Secretaire extends Personne {
    private String numeroBureau;
    private static int nbSecretaires = 0;

    public Secretaire(String nom, String prenom, String rue, String ville, String numeroBureau) {
        super(nom, prenom, rue, ville);
        this.numeroBureau = numeroBureau;
        nbSecretaires++;
    }

    public String toString() {
        return super.toString() + ", Bureau: " + numeroBureau;
    }

    public void ecrirePersonne() {
        System.out.println("Secretaire : " + this.toString());
    }

    public static int nbSecretaires() {
        return nbSecretaires;
    }
}

class Enseignant extends Personne {
    private String specialite;
    private static int nbEnseignants = 0;
    public Enseignant(String nom, String prenom, String rue, String ville, String specialite) {
        super(nom, prenom, rue, ville);
        this.specialite = specialite;
        nbEnseignants++;
    }
    public String toString() {
        return super.toString() + ", Specialite: " + specialite;
    }
    public void ecrirePersonne() {
        System.out.println("Enseignant : " + this.toString());
    }
    public static int nbEnseignants() {
        return nbEnseignants;
    }
}

class Etudiant extends Personne {
    private String diplomeEnCours;
    private static int nbEtudiants = 0;
    public Etudiant(String nom, String prenom, String rue, String ville, String diplomeEnCours) {
        super(nom, prenom, rue, ville);
        this.diplomeEnCours = diplomeEnCours;
        nbEtudiants++;
    }
    public String toString() {
        return super.toString() + ", Diplôme: " + diplomeEnCours;
    }
    public void ecrirePersonne() {
        System.out.println("etudiant : " + this.toString());
    }
    public static int nbEtudiants() {
        return nbEtudiants;
    }
}


public class TestPersonne {
    public static void main(String[] args) {
        Secretaire S = new Secretaire("Said", "Abidi", "Rue Elamal", "Casablanca", "A123");
        S.ecrirePersonne();
        Enseignant E = new Enseignant("Ahmed", "Sbihi", "Rue Bel Air", "Fès", "Informatique");
        E.ecrirePersonne();
        Etudiant E1 = new Etudiant("Samir", "Merras", "rue saules", "Oujda", "licence informatique");
        Etudiant E2 = new Etudiant("Hamid", "Nissani", "rue d'olivier", "Taza", "DUT informatique");
        E2.ecrirePersonne();
        System.out.println("Apres modification dadresses");
        E.modifierPersonne("rue du grenadier", "Rabat");
        S.modifierPersonne("rue Taounat", "Safi");
        System.out.println("Statistique");
        Personne.nbPersonnes();
    }
}