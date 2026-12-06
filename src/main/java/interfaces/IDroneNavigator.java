package interfaces;

import exceptions.DeplacementException;
import modele.Position3D;

public interface IDroneNavigator {

    void allerVers(Position3D cible) throws DeplacementException;

    void retourPointDeDepart() throws DeplacementException;
}
