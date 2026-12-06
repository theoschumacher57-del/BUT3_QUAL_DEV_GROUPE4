package strategy;

import java.util.EnumMap;
import java.util.Map;

import enumerations.ECommandeDrone;
import exceptions.DeplacementException;
import interfaces.IDrone;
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

    @FunctionalInterface
    protected interface ActionDrone {
        void executer(IDrone drone) throws DeplacementException;
    }

    private final Map<ECommandeDrone, ActionDrone> actions = new EnumMap<>(ECommandeDrone.class);

    public DroneVolStrategy() {
        enregistrerAction(ECommandeDrone.DECOLLER, this::decoller);
        enregistrerAction(ECommandeDrone.ATTERRIR, this::atterrir);
        enregistrerAction(ECommandeDrone.PIVOTER_GAUCHE, drone -> drone.setSens(drone.getSens().gauche()));
        enregistrerAction(ECommandeDrone.PIVOTER_DROITE, drone -> drone.setSens(drone.getSens().droite()));
        enregistrerAction(ECommandeDrone.STATIONNAIRE, drone -> {
            // Vol stationnaire : le drone maintient sa position, rien ne change.
        });
    }

    protected final void enregistrerAction(ECommandeDrone commande, ActionDrone action) {
        if (commande == null || action == null) {
            throw new IllegalArgumentException("La commande et son action sont obligatoires.");
        }
        actions.put(commande, action);
    }

    @Override
    public void executer(IDrone drone, ECommandeDrone commande) throws DeplacementException {
        if (drone == null || commande == null) {
            throw new IllegalArgumentException("Le drone et la commande sont obligatoires.");
        }
        if (commande.estDeplacement()) {
            deplacer(drone, commande);
            return;
        }
        ActionDrone action = actions.get(commande);
        if (action != null) {
            action.executer(drone);
        }
    }

    private void decoller(IDrone drone) throws DeplacementException {
        if (drone.estEnVol()) {
            throw new DeplacementException("Décollage impossible : le drone est déjà en vol.");
        }
        changerAltitude(drone, ALTITUDE_DECOLLAGE);
    }

    private void atterrir(IDrone drone) throws DeplacementException {
        changerAltitude(drone, ALTITUDE_SOL);
    }

    private void changerAltitude(IDrone drone, int altitude) throws DeplacementException {
        Position3D actuelle = drone.getPosition();
        allerA(drone, new Position3D(actuelle.getX(), actuelle.getY(), altitude));
    }

    private void deplacer(IDrone drone, ECommandeDrone commande) throws DeplacementException {
        if (!drone.estEnVol()) {
            throw new DeplacementException("Déplacement impossible : le drone est au sol, il doit d'abord décoller.");
        }
        Position3D actuelle = drone.getPosition();
        allerA(drone, new Position3D(actuelle.getX() + commande.getDx(),
                actuelle.getY() + commande.getDy(),
                actuelle.getZ() + commande.getDz()));
    }

    private void allerA(IDrone drone, Position3D nouvelle) throws DeplacementException {
        if (!drone.getPerimetre().contient(nouvelle)) {
            throw new DeplacementException("Déplacement impossible : " + nouvelle
                    + " est hors du périmètre autorisé.");
        }
        drone.setPosition(nouvelle);
    }
}
