package modele;

import enumerations.EDirection;
import interfaces.IDrone;
import interfaces.IPerimetre;

public class Drone implements IDrone {

    private final IPerimetre perimetre;
    private final Position3D positionDepart;
    private Position3D position;
    private EDirection sens;

    public Drone(Position3D position, EDirection sens, IPerimetre perimetre) {
        if (perimetre == null) {
            throw new IllegalArgumentException("Le périmètre est obligatoire.");
        }
        if (sens == null) {
            throw new IllegalArgumentException("L'orientation est obligatoire.");
        }
        this.perimetre = perimetre;
        this.sens = sens;
        verifierDansPerimetre(position);
        this.positionDepart = position;
        this.position = position;
    }

    @Override
    public Position3D getPosition() {
        return position;
    }

    @Override
    public void setPosition(Position3D position) {
        verifierDansPerimetre(position);
        this.position = position;
    }

    @Override
    public Position3D getPositionDepart() {
        return positionDepart;
    }

    @Override
    public EDirection getSens() {
        return sens;
    }

    @Override
    public void setSens(EDirection sens) {
        if (sens == null) {
            throw new IllegalArgumentException("L'orientation est obligatoire.");
        }
        this.sens = sens;
    }

    @Override
    public IPerimetre getPerimetre() {
        return perimetre;
    }

    private void verifierDansPerimetre(Position3D position) {
        if (!perimetre.contient(position)) {
            throw new IllegalArgumentException("La position " + position
                    + " est hors du périmètre autorisé " + perimetre + ".");
        }
    }

    @Override
    public String toString() {
        return "Drone : position X = " + position.getX() + ", Y = " + position.getY()
                + ", Z = " + position.getZ() + ", orienté : " + sens;
    }

    @Override
    public boolean estEnVol() {
        return position.getZ() > 0;
    }
}
