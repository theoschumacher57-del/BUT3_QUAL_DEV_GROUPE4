package interfaces;

import enumerations.ECommandeDrone;
import exceptions.DeplacementException;

public interface IDronePilot {

    IDrone getDrone();

    void commande(ECommandeDrone commande) throws DeplacementException;
}
