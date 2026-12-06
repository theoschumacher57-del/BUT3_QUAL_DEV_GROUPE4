package strategy;

import enumerations.ECommandeDrone;
import exceptions.DeplacementException;
import interfaces.IDrone;

public interface IDroneStrategy {

    void executer(IDrone drone, ECommandeDrone commande) throws DeplacementException;
}
