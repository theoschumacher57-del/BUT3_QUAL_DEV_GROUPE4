package service;

import enumerations.ECommandeDrone;
import exceptions.DeplacementException;
import modele.Drone;
import strategy.DroneVolStrategy;
import strategy.IDroneStrategy;


public class DroneManager {

    private final Drone drone;
    private IDroneStrategy strategy;

    public DroneManager(Drone drone) {
        this(drone, new DroneVolStrategy());
    }

    public DroneManager(Drone drone, IDroneStrategy strategy) {
        this.drone = drone;
        this.strategy = strategy;
    }

    public void setStrategy(IDroneStrategy strategy) {
        this.strategy = strategy;
    }

    public void commande(ECommandeDrone commande) throws DeplacementException {
        strategy.executer(drone, commande);
    }

    public Drone getDrone() {
        return drone;
    }
}
