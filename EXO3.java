interface VendableKilo {
    double vendre(double quantite); 
}

interface VendablePiece {
    double vendre(int quantite); 
}

interface Solde {
    void lanceSolde(double pourcentage);
    void termineSolde(double pourcentage);
}

class Article {
    protected double prixAchat;
    protected double prixVente;
    protected String nom;
    protected String fournisseur;

    public Article(double pa, double pv, String n, String f) {
        this.prixAchat = pa;
        this.prixVente = pv;
        this.nom = n;
        this.fournisseur = f;
    }

    public double rendement() {
        return (prixVente - prixAchat) / prixAchat;
    }

    public String toString() {
        return nom + " (" + fournisseur + ")";
    }
}

class ArticleElectromenager extends Article implements VendablePiece, Solde {
    private int stockPieces; 

    public ArticleElectromenager(double pa, double pv, String n, String f) {
        super(pa, pv, n, f);
        this.stockPieces = 0;
    }

    public void remplirStock(int qte) {
        this.stockPieces += qte;
    }

    public double vendre(int quantite) {
        if (quantite <= stockPieces) {
            stockPieces -= quantite;
            return quantite * prixVente;
        }
        return 0;
    }

    public void lanceSolde(double pourcent) {
        this.prixVente = this.prixVente * (1 - pourcent / 100);
    }

    public void termineSolde(double pourcent) {
        this.prixVente = this.prixVente / (1 - pourcent / 100);
    }

    public String toString() {
        return super.toString() + " Stock: " + stockPieces + " pcs, Prix: " + prixVente;
    }
}

class ArticlePrimeur extends Article implements VendableKilo {
    private double stockKilo;

    public ArticlePrimeur(double pa, double pv, String n, String f) {
        super(pa, pv, n, f);
        this.stockKilo = 0;
    }

    public void remplirStock(double qte) {
        this.stockKilo += qte;
    }

    public double vendre(double quantite) {
        if (quantite <= stockKilo) {
            stockKilo -= quantite;
            return quantite * prixVente;
        }
        return 0;
    }

    public String toString() {
        return super.toString() + " Stock: " + stockKilo + " kg, Prix: " + prixVente;
    }
}
public class GestionMagasin {
    public static void main(String[] args) {
        ArticleElectromenager tv = new ArticleElectromenager(2000, 3000, "TV Samsung", "Samsung");
        ArticlePrimeur pomme = new ArticlePrimeur(5, 10, "Pommes", "BioFerme");

        tv.remplirStock(10);
        pomme.remplirStock(50);

        System.out.println(tv);
        System.out.println(pomme);

        double v1 = tv.vendre(2);
        double v2 = pomme.vendre(5.5);

        System.out.println("Vente TV: " + v1);
        System.out.println("Vente Pommes: " + v2);
        
        tv.lanceSolde(20);
        System.out.println("Apres solde TV: " + tv);
    }
}