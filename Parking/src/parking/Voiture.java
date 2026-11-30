package parking;

/** Une voiture : 2,50 € de l'heure. */
public class Voiture extends Vehicule {

    public Voiture(String immatriculation) {
        super(immatriculation);
    }

    @Override
    public String getType() {
        return "Voiture";
    }

    @Override
    public double tarifHoraire() {
        return 2.50;
    }
}
