package parking;

import java.util.Locale;

/** Scénario de test du parking. */
public class Main {
	
    static String mention(int taux) {
        if (taux == 100) {
            return "complet";
        } else if (taux >= 60) {
            return "chargé";
        } else {
            return "fluide";
        }
    }

    public static void main(String[] args) {
        Parking parking = new Parking("Parking de la Gare", 5);

        System.out.println("=== Arrivées ===");
        parking.entrer(new Voiture("AB-123-CD"));
        parking.entrer(new Moto("EF-456-GH"));
        parking.entrer(new Voiture("IJ-789-KL"));
        parking.entrer(new Voiture("MN-321-OP"));
        parking.afficher();
        afficherBilan(parking);

        System.out.println("\n=== Sorties ===");
        // Journal des sorties : immatriculation;durée en minutes
        String journal = "EF-456-GH;45/AB-123-CD;95/MN-321-OP;20/IJ-789-KL;420";
        for (String ligne : journal.split("/")) {
            String[] morceaux = ligne.split(";");
            int minutes = Integer.parseInt(morceaux[1]);
            Ticket ticket = parking.sortir(morceaux[0], minutes);
            if (ticket != null) {
                System.out.println(ticket);
            }
        }
        parking.sortir("ZZ-000-ZZ", 60);
        afficherBilan(parking);

        System.out.println("\n=== Affluence ===");
        for (int i = 1; i < 6; i++) {
            parking.entrer(new Voiture("GG-00" + i));
        }
        afficherBilan(parking);

        System.out.printf(Locale.FRANCE, "%nRecette du jour : %.2f €%n",
                parking.getRecette());
    }

    static void afficherBilan(Parking parking) {
        int taux = parking.tauxOccupation();
        System.out.println("Places libres : " + parking.placesLibres() + "/"
                + parking.getCapacite());
        System.out.println("Occupation : " + parking.jauge() + " " + taux
                + " % (" + mention(taux) + ")");
    }


}

