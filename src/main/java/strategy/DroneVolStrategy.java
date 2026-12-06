package strategy;

import enumerations.ECommandeDrone;
import exceptions.DeplacementException;
import modele.Drone;
import modele.Position3D;

public class DroneVolStrategy implements IDroneStrategy {

    public static final int ALTITUDE_DECOLLAGE = 1;

    public static final int ALTITUDE_SOL = 0;

    @Override
    public void executer(Drone drone, ECommandeDrone commande) throws DeplacementException {
        switch (commande) {
            case DECOLLER:
                decoller(drone);
                break;
            case ATTERRIR:
                atterrir(drone);
                break;
            case STATIONNAIRE:
                // Vol stationnaire : le drone maintient sa position, rien ne change.
                break;
            default:
                break;
        }
    }

    private void decoller(Drone drone) throws DeplacementException {
        if (drone.estEnVol()) {
            throw new DeplacementException("Décollage impossible : le drone est déjà en vol.");
        }
        changerAltitude(drone, ALTITUDE_DECOLLAGE);
    }

    private void atterrir(Drone drone) throws DeplacementException {
        changerAltitude(drone, ALTITUDE_SOL);
    }

    private void changerAltitude(Drone drone, int altitude) throws DeplacementException {
        Position3D actuelle = drone.getPosition();
        Position3D nouvelle = new Position3D(actuelle.getX(), actuelle.getY(), altitude);
        if (!drone.getPerimetre().contient(nouvelle)) {
            throw new DeplacementException("Déplacement impossible : " + nouvelle
                    + " est hors du périmètre autorisé.");
        }
        drone.setPosition(nouvelle);
    }
}