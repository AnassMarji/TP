package srcc;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

public class Client {

    private String CodeClient;
    private String NomClient;
    private String AdrClient;
    private String TelClient;

    private int maxCommandes = 100;

    private List<Commande> ListeCommandes;

    public Client(String codeClient, String nomClient, String adrClient, String telClient) {
        this.CodeClient = codeClient;
        this.NomClient = nomClient;
        this.AdrClient = adrClient;
        this.TelClient = telClient;
        this.ListeCommandes = new ArrayList<>();
    }

    /**
     * Enregistre une commande. Retourne true si ajouté, false si la limite est atteinte.
     */
    public boolean EnregistrerCommande(Commande commande) {
        if (ListeCommandes.size() < maxCommandes) {
            ListeCommandes.add(commande);
            System.out.println("Commande enregistree: " + commande);
            return true;
        } else {
            System.out.println("Limite maximale de commandes atteinte pour le client: " + this.CodeClient);
            return false;
        }
    }

    /**
     * Supprime la commande par son numéro. Retourne true si supprimée, false sinon.
     */
    public boolean SupprimerCommande(int NumCommande) {
        Iterator<Commande> it = ListeCommandes.iterator();
        while (it.hasNext()) {
            Commande c = it.next();
            if (c.getNumCommande() == NumCommande) {
                it.remove();
                System.out.println("Commande supprimee: " + c);
                return true;
            }
        }
        System.out.println("Commande non trouvee avec le numero: " + NumCommande);
        return false;
    }

    // Getters
    public String getCodeClient() {
        return CodeClient;
    }

    public String getNomClient() {
        return NomClient;
    }

    public String getAdrClient() {
        return AdrClient;
    }

    public String getTelClient() {
        return TelClient;
    }

    public List<Commande> getListeCommandes() {
        return ListeCommandes;
    }

    /**
     * toString retourne les infos du client ET la liste complète des commandes (si présentes).
     */
    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("Client [CodeClient=").append(CodeClient)
          .append(", NomClient=").append(NomClient)
          .append(", AdrClient=").append(AdrClient)
          .append(", TelClient=").append(TelClient)
          .append(", NombreCommandes=").append(ListeCommandes.size())
          .append("]");
        if (!ListeCommandes.isEmpty()) {
            sb.append(System.lineSeparator()).append("  Commandes:");
            for (Commande cmd : ListeCommandes) {
                sb.append(System.lineSeparator()).append("    ").append(cmd.toString());
            }
        }
        return sb.toString();
    }
}
