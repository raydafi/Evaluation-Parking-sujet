package parking;

/** Une moto : 1,20 € de l'heure. */
public class Moto extends Vehicule {

    public Moto(String immatriculation) {
        super(immatriculation);
    }

    @Override
    public String getType() {
        return "Moto";
    }
    
    @Override
    public double tarifHoraire() {
        return 1.20;
    }

    @Override
    public String toString() {
        return "Moto " + getImmatriculation() + " (deux-roues)";
    }
}
