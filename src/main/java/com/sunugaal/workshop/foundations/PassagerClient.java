package com.sunugaal.workshop.foundations;

import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.io.PrintWriter;
import java.net.Socket;
import java.util.concurrent.ThreadLocalRandom;
public class PassagerClient {
    public static void main(String[] args) {
        final String SERVER_ADDRESS = "127.0.0.1"; // localhost
        final int SERVER_PORT = 9090;
        System.out.println("👤 [Service Passager] Tentative de connexion au serveur chauffeur...");
        try (Socket socket = new Socket(SERVER_ADDRESS, SERVER_PORT)) {
            System.out.println("✅ Connecté au service chauffeur !");
            // Outils pour envoyer un message au serveur
            PrintWriter writer = new PrintWriter(socket.getOutputStream(), true);
            // Outils pour lire la réponse du serveur
            BufferedReader reader = new BufferedReader(new InputStreamReader(socket.getInputStream()));
            // Simuler des coordonnées GPS aléatoires
            double lat = ThreadLocalRandom.current().nextDouble(14.6, 14.8);
            double lon = ThreadLocalRandom.current().nextDouble(-17.5, -17.3);
            String gpsCoords = String.format("LAT: %.6f, LON: %.6f", lat, lon);
            // Envoyer les coordonnées
            System.out.println("-> Envoi de la position : " + gpsCoords);
            writer.println(gpsCoords);
            // Attendre et lire la réponse du serveur
            String response = reader.readLine();
            System.out.println("<- Réponse du serveur : " + response);
        } catch (Exception e) {
            System.err.println("Impossible de se connecter au serveur : " + e.getMessage());
        }
        // Le socket est automatiquement fermé à la fin du bloc 'try'.
    }
}
