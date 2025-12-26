import java.util.ArrayList;
import java.util.ListIterator;

abstract class ObjetGraphique {
    protected int x;
    protected int y;

    public ObjetGraphique() {
        this.x = 0;
        this.y = 0;
    }
    
    public ObjetGraphique(int x, int y) {
        this.x = x;
        this.y = y;
    }
    
    public ObjetGraphique(ObjetGraphique og) {
        this.x = og.x;
        this.y = og.y;
    }

    public void setPosition(int x, int y) {
        this.x = x;
        this.y = y;
    }
    
    public void deplacer(int dx, int dy) {
        this.x += dx;
        this.y += dy;
    }
    
    public abstract void affiche();
}

class Rectangle extends ObjetGraphique {
    protected double largeur;
    protected double hauteur;

    public Rectangle(int x, int y, double l, double h) {
        super(x, y);
        this.largeur = l;
        this.hauteur = h;
    }

    public void affiche() {
        System.out.println("Rectangle: pos(" + x + "," + y + ") dim(" + largeur + "x" + hauteur + ")");
    }
}

class Bouton extends Rectangle {
    private String text;

    public Bouton(int x, int y, double l, double h, String text) {
        super(x, y, l, h);
        this.text = text;
    }

    public void affiche() {
        System.out.println("Bouton: " + text + " pos(" + x + "," + y + ")");
    }
}

class Cercle extends ObjetGraphique {
    private double rayon;

    public Cercle(int x, int y, double rayon) {
        super(x, y);
        this.rayon = rayon;
    }

    public void affiche() {
        System.out.println("Cercle: rayon " + rayon + " pos(" + x + "," + y + ")");
    }
}

class ListeObjetGraphique {
    private ObjetGraphique[] liste;
    private int index;

    public ListeObjetGraphique(int taille) {
        liste = new ObjetGraphique[taille];
        index = 0;
    }

    public void ajouter(ObjetGraphique obj) {
        if (index < liste.length) {
            liste[index] = obj;
            index++;
        } else {
            System.out.println("Tableau plein");
        }
    }

    public void afficheObjetsGraphique() {
        for (int i = 0; i < index; i++) {
            liste[i].affiche();
        }
    }
}

public class TestGraphique {
    public static void main(String[] args) {
        ListeObjetGraphique maListe = new ListeObjetGraphique(5);
        maListe.ajouter(new Cercle(10, 10, 5));
        maListe.ajouter(new Rectangle(20, 30, 100, 50));
        maListe.ajouter(new Bouton(0, 0, 80, 20, "OK"));
        maListe.afficheObjetsGraphique();

        System.out.println("ArrayList");
        ArrayList<ObjetGraphique> listeAL = new ArrayList<>();
        listeAL.add(new Cercle(5, 5, 10.5));
        listeAL.add(new Bouton(10, 10, 50, 20, "Annuler"));

        ListIterator<ObjetGraphique> it = listeAL.listIterator();
        while(it.hasNext()) {
            it.next().affiche();
        }
    }
}