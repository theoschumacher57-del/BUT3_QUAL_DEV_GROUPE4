package interfaces;

import modele.Position3D;

public interface IPerimetre {

    boolean contient(Position3D position);

    Position3D getMin();

    Position3D getMax();
}
