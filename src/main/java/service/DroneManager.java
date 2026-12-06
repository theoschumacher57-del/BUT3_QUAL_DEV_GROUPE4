package service;

import enumerations.ECommandeDrone;
import exceptions.DeplacementException;
import interfaces.IDrone;
import interfaces.IDroneNavigator;
import interfaces.IDronePilot;
import modele.Position3D;
import strategy.DroneVolStrategy;
import strategy.IDroneStrategy;

public class DroneManager implements IDronePilot {

    private final IDrone drone;
    private IDroneStrategy strategy;
    private final IDroneNavigator navigator;

    public DroneManager(IDrone drone) {
        this(drone, new DroneVolStrategy());
    }

    public DroneManager(IDrone drone, IDroneStrategy strategy) {
        this(drone, strategy, null);
    }

    public DroneManager(IDrone drone, IDroneStrategy strategy, IDroneNavigator navigator) {
        if (drone == null) {
            throw new IllegalArgumentException("Le drone est obligatoire.");
        }
        if (strategy == null) {
            throw new IllegalArgumentException("La stratégie est obligatoire.");
        }
        this.drone = drone;
        this.strategy = strategy;
        this.navigator = navigator != null ? navigator : new DroneNavigator(this);
    }

    public void setStrategy(IDroneStrategy strategy) {
        if (strategy == null) {
            throw new IllegalArgumentException("La stratégie est obligatoire.");
        }
        this.strategy = strategy;
    }

    @Override
    public void commande(ECommandeDrone commande) throws DeplacementException {
        strategy.executer(drone, commande);
    }

    @Override
    public IDrone getDrone() {
        return drone;
    }

    /**
     * US8 : Délègue au navigateur le calcul et l'exécution du trajet vers une cible (X, Y, Z).
     */
    public void allerVers(Position3D cible) throws DeplacementException {
        navigator.allerVers(cible);
    }

    /**
     * US9 : Délègue au navigateur le retour à la position initiale (X0, Y0) et l'atterrissage.
     */
    public void retourPointDeDepart() throws DeplacementException {
        navigator.retourPointDeDepart();
    }
}
