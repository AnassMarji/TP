package srcc;

import java.io.*;
import java.util.*;

public class Program {
    public static void main(String[] args) {
        // Creation clients & commandes (sample data)
        Client cl1 = new Client("C1", "Soukaina", "Casa", "0611223344");
        Client cl2 = new Client("C2", "Imane", "Fès", "0677889900");
        ClientFidel cl3 = new ClientFidel("C3", "Youssef", "Rabat", "0655667788", "FID123", 10f);

        Commande c1 = new Commande(1, new Date(), "Fournisseur A");
        Commande c2 = new Commande(2, new Date(), "Fournisseur B");
        Commande c3 = new Commande(3, new Date(), "Fournisseur C");
        Commande c4 = new Commande(1, new Date(), "Fournisseur D"); // same NumCommande as c1

        // Enregistrement
        cl1.EnregistrerCommande(c1);
        cl1.EnregistrerCommande(c2);
        cl2.EnregistrerCommande(c3);

        System.out.println("\nAvant suppression : ");
        System.out.println(cl1);

        cl1.SupprimerCommande(1);

        System.out.println("\nAprès suppression : ");
        System.out.println(cl1);

        // Tri des commandes de cl1
        Collections.sort(cl1.getListeCommandes());
        System.out.println("\nCommandes triées de cl1 : " + cl1.getListeCommandes());

        // Set pour éliminer doublons (equals/hashCode basé sur NumCommande)
        Set<Commande> commandesSansDoublons = new HashSet<>();
        commandesSansDoublons.add(c1);
        commandesSansDoublons.add(c2);
        commandesSansDoublons.add(c4); // c1 and c4 have same NumCommande => treated as duplicate
        System.out.println("\nSet commandes sans doublons : " + commandesSansDoublons);

        // Map des clients (code -> client)
        List<Client> clients = Arrays.asList(cl1, cl2, cl3);
        Map<String, Client> mapClients = new HashMap<>();
        for (Client c : clients) {
            mapClients.put(c.getCodeClient(), c);
        }
        System.out.println("\nMap des clients : " + mapClients);

        // --- Ecrire les clients dans clients.txt (TP requirement) ---
        String filename = "clients.txt"; // will be created in the project's working directory
        writeClientsToFile(filename, clients);

        // --- Lire et afficher le contenu du fichier (TP requirement) ---
        readFileAndPrint(filename);
    }

    private static void writeClientsToFile(String filename, List<Client> clients) {
        try (BufferedWriter bw = new BufferedWriter(new FileWriter(filename))) {
            for (Client c : clients) {
                bw.write(c.toString());
                bw.newLine();
                bw.write("-----");
                bw.newLine();
            }
            System.out.println("\nClients écrits dans le fichier: " + filename);
        } catch (IOException e) {
            System.err.println("Erreur lors de l'écriture du fichier: " + e.getMessage());
            e.printStackTrace();
        }
    }

    private static void readFileAndPrint(String filename) {
        System.out.println("\nLecture du fichier " + filename + " :");
        try (BufferedReader br = new BufferedReader(new FileReader(filename))) {
            String line;
            while ((line = br.readLine()) != null) {
                System.out.println(line);
            }
        } catch (FileNotFoundException e) {
            System.err.println("Fichier non trouvé: " + filename);
        } catch (IOException e) {
            System.err.println("Erreur lors de la lecture du fichier: " + e.getMessage());
            e.printStackTrace();
        }
    }
}
