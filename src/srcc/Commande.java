package srcc;

import java.util.Date;
import java.text.SimpleDateFormat;

public class Commande implements Comparable<Commande> {
    private int NumCommande;
    private Date DateCommande;
    private String NomFournisseur;

    public Commande(int numCommande, Date dateCommande, String nomFournisseur) {
        this.NumCommande = numCommande;
        this.DateCommande = dateCommande;
        this.NomFournisseur = nomFournisseur;
    }

    public int getNumCommande() {
        return NumCommande;
    }

    public void setNumCommande(int numCommande) {
        this.NumCommande = numCommande;
    }

    public Date getDateCommande() {
        return DateCommande;
    }

    public void setDateCommande(Date dateCommande) {
        this.DateCommande = dateCommande;
    }

    public String getNomFournisseur() {
        return NomFournisseur;
    }

    public void setNomFournisseur(String nomFournisseur) {
        this.NomFournisseur = nomFournisseur;
    }

    @Override
    public String toString() {
        String dateStr = (DateCommande == null) ? "null"
                : new SimpleDateFormat("dd/MM/yyyy HH:mm").format(DateCommande);
        return "Commande [NumCommande=" + NumCommande + ", DateCommande=" + dateStr
                + ", NomFournisseur=" + NomFournisseur + "]";
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj)
            return true;
        if (obj == null || getClass() != obj.getClass())
            return false;
        Commande other = (Commande) obj;
        return this.NumCommande == other.NumCommande;
    }

    @Override
    public int hashCode() {
        return Integer.hashCode(NumCommande);
    }

    @Override
    public int compareTo(Commande other) {
        if (other == null) return 1;
        if (this.DateCommande == null && other.DateCommande == null) return 0;
        if (this.DateCommande == null) return -1;
        if (other.DateCommande == null) return 1;
        return this.DateCommande.compareTo(other.DateCommande);
    }
}
