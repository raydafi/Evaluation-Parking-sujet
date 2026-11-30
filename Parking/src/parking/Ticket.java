package parking;

import java.util.Locale;

/** Le ticket remis à la sortie du parking. */
public class Ticket {

    private int prochainNumero = 1;            // partagé par tous les tickets

    private final int numero;
    private final String immatriculation;
    private final int minutes;
    private final double montant;

    public Ticket(String immatriculation, int minutes, double montant) {
        this.numero = prochainNumero;
        prochainNumero++;
        this.immatriculation = immatriculation;
        this.minutes = minutes;
        this.montant = montant;
    }

    public double getMontant() {
        return montant;
    }

    @Override
    public String toString() {
        return String.format(Locale.FRANCE, "Ticket n°%d - %s - %d min - %.2f €",
                numero, immatriculation, minutes, montant);
    }
}

