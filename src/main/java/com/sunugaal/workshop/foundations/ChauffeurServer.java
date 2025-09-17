package com.sunugaal.workshop.foundations;
import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.io.PrintWriter;
import java.net.ServerSocket;
import java.net.Socket;
public class ChauffeurServer {
    public static void main(String[] args) {
        final int PORT = 9090;
        System.out.println("🚖 [Service Chauffeur] Démarrage du serveur, en attente sur le port " + PORT);

        try (ServerSocket serverSocket = new ServerSocket(PORT)) {
            // Le serveur tourne indéfiniment pour accepter de nouvelles connexions
            while (true) {
                // serverSocket.accept() est une opération BLOQUANTE.
                // Le programme attend ici jusqu'à ce qu'un client se connecte.
                System.out.println("... en attente d'une connexion de passager ...");
                try (Socket clientSocket = serverSocket.accept()) {
                    System.out.println("✅ Passager connecté depuis " + clientSocket.getInetAddress());

                    // Outils pour lire le message du client
                    InputStreamReader streamReader = new InputStreamReader(clientSocket.getInputStream());
                    BufferedReader reader = new BufferedReader(streamReader);
                    // Outils pour envoyer une réponse au client
                    PrintWriter writer = new PrintWriter(clientSocket.getOutputStream(), true);
                    // Lire la ligne de données envoyée par le passager
                    String line = reader.readLine();
                    System.out.println("📍 Coordonnées reçues : " + line);
                    // Envoyer un accusé de réception
                    writer.println("Message reçu : " + line);
                } catch (Exception e) {
                    System.err.println("Erreur avec la connexion du passager: " + e.getMessage());
                }
                // Une fois le bloc 'try' terminé, le 'clientSocket' est automatiquement fermé.
            }
        } catch (Exception e) {
            System.err.println("Impossible de démarrer le serveur: " + e.getMessage());
        }
    }
}
