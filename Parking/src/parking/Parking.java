package parking;

/** Un parking de quelques places. */
public class Parking {

    private final String nom;
    private Vehicule[] places;
    private double recette;

    public Parking(String nom, int capacite) {
        this.nom = nom;
        this.places = new Vehicule[capacite];
    }

    public String getNom() {
        return nom;
    }

    public int getCapacite() {
        return places.length;
    }

    public double getRecette() {
        return recette;
    }

    /** Gare le véhicule sur la première place libre. */
    public void entrer(Vehicule v) {
        for (int i = 0; i < places.length; i++) {
            if (places[i] == null) {
                places[i] = v;
                System.out.println(v.getImmatriculation() + " se gare place "
                        + (i + 1) + ".");
                return;
            }
        }
        System.out.println("Parking complet : " + v.getImmatriculation()
                + " refusé.");
    }

    /** Indice de la place occupée par ce véhicule, ou -1. */
    private int indexDe(String immatriculation) {
        for (int i = 0; i < places.length-1; i++) {

            if (places[i] != null && places[i].getImmatriculation().equals(immatriculation)) {
                return i;
            }
        }
        return -1;
    }

    /** Libère la place et renvoie le ticket, ou null si le véhicule est absent. */
    public Ticket sortir(String immatriculation, int minutes) {
        int index = indexDe(immatriculation);
        if (index == -1) {
            System.out.println("Véhicule introuvable : " + immatriculation);
            return null;
        }
        Vehicule v = places[index];
        places[index] = null;
        double montant = v.calculerTarif(minutes);
        recette += montant;
        return new Ticket(v.getImmatriculation(), minutes, montant);
    }

    public int placesLibres() {
        int libres = 0;
        for (int i = 0; i <= places.length-1; i++) {
            if (places[i] == null) {
                libres++;
            }
        }
        return libres;
    }

    /** Pourcentage de places occupées. */
    public int tauxOccupation() {
        return (places.length - placesLibres()) * 100 / places.length;
    }

    /** Jauge de 10 caractères : un # par tranche de 10 %. */
    public String jauge() {
        int pleins = tauxOccupation() / 10;
        String barre = "";
        for (int i = 0; i < 10; i++) {
            barre += (i < pleins) ? "#" : "-";
        }
        return "[" + barre + "]";
    }

    public void afficher() {
        System.out.println("--- " + nom + " ---");
        for (int i = 0; i < places.length; i++) {
            String occupant = (places[i] == null) ? "libre" : places[i].toString();
            System.out.println("Place " + (i + 1) + " : " + occupant);
        }
    }
}

