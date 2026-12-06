package interfaces;

import enumerations.EDirection;
import modele.Position3D;

public interface IDrone {

    Position3D getPosition();

    void setPosition(Position3D position);

    Position3D getPositionDepart();

    EDirection getSens();

    void setSens(EDirection sens);

    IPerimetre getPerimetre();

    boolean estEnVol();
}
