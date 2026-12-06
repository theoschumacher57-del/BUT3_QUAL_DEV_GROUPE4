package service;

import enumerations.ECommandeDrone;
import exceptions.DeplacementException;
import interfaces.IDrone;
import interfaces.IDroneNavigator;
import interfaces.IDronePilot;
import modele.Position3D;

/**
 * Service dédié à la navigation autonome 3D d'un drone (US8 et US9).
 */
public class DroneNavigator implements IDroneNavigator {

    private static final int ALTITUDE_SOL = 0;

    private final IDronePilot pilot;

    public DroneNavigator(IDronePilot pilot) {
        if (pilot == null) {
            throw new IllegalArgumentException("Le pilote du drone est obligatoire.");
        }
        this.pilot = pilot;
    }

    @Override
    public void allerVers(Position3D cible) throws DeplacementException {
        if (cible == null) {
            throw new DeplacementException("Déplacement impossible : la position cible est nulle.");
        }
        IDrone drone = pilot.getDrone();
        if (!drone.getPerimetre().contient(cible)) {
            throw new DeplacementException("Déplacement impossible : " + cible
                    + " est hors du périmètre autorisé.");
        }

        Position3D actuelle = drone.getPosition();
        if (actuelle.equals(cible)) {
            return;
        }

        boolean deplacementHorizontal = actuelle.getX() != cible.getX() || actuelle.getY() != cible.getY();

        // Décollage automatique si le drone est au sol et doit bouger ou monter
        if (!drone.estEnVol() && (deplacementHorizontal || cible.getZ() > ALTITUDE_SOL)) {
            pilot.commande(ECommandeDrone.DECOLLER);
        }

        int altitudeCroisiere = (deplacementHorizontal && cible.getZ() == ALTITUDE_SOL)
                ? drone.getPosition().getZ()
                : cible.getZ();

        ajusterAltitude(altitudeCroisiere);
        deplacerHorizontalement(cible.getX(), cible.getY());

        if (cible.getZ() == ALTITUDE_SOL && drone.estEnVol()) {
            pilot.commande(ECommandeDrone.ATTERRIR);
        }
    }

    @Override
    public void retourPointDeDepart() throws DeplacementException {
        Position3D depart = pilot.getDrone().getPositionDepart();
        Position3D cibleSol = new Position3D(depart.getX(), depart.getY(), ALTITUDE_SOL);
        allerVers(cibleSol);
        if (pilot.getDrone().estEnVol()) {
            pilot.commande(ECommandeDrone.ATTERRIR);
        }
    }

    private void ajusterAltitude(int zCible) throws DeplacementException {
        IDrone drone = pilot.getDrone();
        while (drone.getPosition().getZ() < zCible) {
            pilot.commande(ECommandeDrone.MONTER);
        }
        while (drone.getPosition().getZ() > zCible) {
            pilot.commande(ECommandeDrone.DESCENDRE);
        }
    }

    private void deplacerHorizontalement(int xCible, int yCible) throws DeplacementException {
        IDrone drone = pilot.getDrone();
        while (drone.getPosition().getX() != xCible || drone.getPosition().getY() != yCible) {
            int dx = Integer.compare(xCible, drone.getPosition().getX());
            int dy = Integer.compare(yCible, drone.getPosition().getY());
            pilot.commande(ECommandeDrone.trouverDeplacement(dx, dy, 0));
        }
    }
}
