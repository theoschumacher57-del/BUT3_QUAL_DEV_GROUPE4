package modele;

import interfaces.IPerimetre;

public final class Perimetre implements IPerimetre {

    private final Position3D min;
    private final Position3D max;

    public Perimetre(Position3D min, Position3D max) {
        if (min == null || max == null) {
            throw new IllegalArgumentException("Les deux coins du périmètre sont obligatoires.");
        }
        if (min.getX() > max.getX() || min.getY() > max.getY() || min.getZ() > max.getZ()) {
            throw new IllegalArgumentException("Périmètre invalide : le minimum " + min
                    + " dépasse le maximum " + max + ".");
        }
        this.min = min;
        this.max = max;
    }

    @Override
    public boolean contient(Position3D position) {
        return position != null
                && position.getX() >= min.getX() && position.getX() <= max.getX()
                && position.getY() >= min.getY() && position.getY() <= max.getY()
                && position.getZ() >= min.getZ() && position.getZ() <= max.getZ();
    }

    @Override
    public Position3D getMin() {
        return min;
    }

    @Override
    public Position3D getMax() {
        return max;
    }

    @Override
    public String toString() {
        return "de " + min + " à " + max;
    }
}
