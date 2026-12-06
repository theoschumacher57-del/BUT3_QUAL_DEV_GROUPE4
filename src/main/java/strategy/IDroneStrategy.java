package strategy;

import enumerations.ECommandeDrone;
import exceptions.DeplacementException;
import modele.Drone;

public interface IDroneStrategy {

    void executer(Drone drone, ECommandeDrone commande) throws DeplacementException;
}