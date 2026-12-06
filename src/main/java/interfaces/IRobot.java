package interfaces;

import enumerations.EDirection;
import modele.Case;

public interface IRobot {
    EDirection getSens();

    void setSens(EDirection sens);

    Case getCaseFinale();

    void setCaseFinale(Case caseFinale);

    IGrille getPelouse();
}
