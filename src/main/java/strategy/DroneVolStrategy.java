package strategy;

import enumerations.ECommandeDrone;
import exceptions.DeplacementException;
import modele.Drone;
import modele.Position3D;

/**
 * Stratégie de pilotage par défaut du drone :
 * décoller, atterrir, vol stationnaire ;
 * déplacements d'une case en X, Y, Z et en diagonale, refusés au sol ou hors du périmètre ;
 * rotation de 90° à gauche ou à droite, sans changer la position.
 * Toute commande refusée lève une DeplacementException et laisse le drone dans l'état où il était.
 */
public class DroneVolStrategy implements IDroneStrategy {

    public static final int ALTITUDE_DECOLLAGE = 1;

    public static final int ALTITUDE_SOL = 0;

    @Override
    public void executer(Drone drone, ECommandeDrone commande) throws DeplacementException {
        if (commande.estDeplacement()) {
            deplacer(drone, commande);
            return;
        }
        switch (commande) {
            case DECOLLER:
                decoller(drone);
                break;
            case ATTERRIR:
                atterrir(drone);
                break;
            case PIVOTER_GAUCHE:
                drone.setSens(drone.getSens().gauche());
                break;
            case PIVOTER_DROITE:
                drone.setSens(drone.getSens().droite());
                break;
            case STATIONNAIRE:
            default:
                // Vol stationnaire : le drone maintient sa position, rien ne change.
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
        allerA(drone, new Position3D(actuelle.getX(), actuelle.getY(), altitude));
    }

    private void deplacer(Drone drone, ECommandeDrone commande) throws DeplacementException {
        if (!drone.estEnVol()) {
            throw new DeplacementException("Déplacement impossible : le drone est au sol, il doit d'abord décoller.");
        }
        Position3D actuelle = drone.getPosition();
        allerA(drone, new Position3D(actuelle.getX() + commande.getDx(),
                actuelle.getY() + commande.getDy(),
                actuelle.getZ() + commande.getDz()));
    }

    private void allerA(Drone drone, Position3D nouvelle) throws DeplacementException {
        if (!drone.getPerimetre().contient(nouvelle)) {
            throw new DeplacementException("Déplacement impossible : " + nouvelle
                    + " est hors du périmètre autorisé.");
        }
        drone.setPosition(nouvelle);
    }
}
