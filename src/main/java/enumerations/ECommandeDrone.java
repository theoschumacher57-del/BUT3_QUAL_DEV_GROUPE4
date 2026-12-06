package enumerations;

public enum ECommandeDrone {

    DECOLLER, ATTERRIR, STATIONNAIRE,

    // déplacements horizontaux (X, Y)
    NORD(0, -1, 0), SUD(0, 1, 0), EST(1, 0, 0), OUEST(-1, 0, 0),

    // déplacements verticaux (Z)
    MONTER(0, 0, 1), DESCENDRE(0, 0, -1),

    // déplacements diagonaux
    NORD_EST(1, -1, 0), NORD_OUEST(-1, -1, 0), SUD_EST(1, 1, 0), SUD_OUEST(-1, 1, 0),

    // rotation sur place
    PIVOTER_GAUCHE, PIVOTER_DROITE;

    private final int dx;
    private final int dy;
    private final int dz;

    ECommandeDrone() {
        this(0, 0, 0);
    }

    ECommandeDrone(int dx, int dy, int dz) {
        this.dx = dx;
        this.dy = dy;
        this.dz = dz;
    }

    public int getDx() {
        return dx;
    }

    public int getDy() {
        return dy;
    }

    public int getDz() {
        return dz;
    }

    /**
     * @return vrai si la commande déplace le drone d'une case.
     */
    public boolean estDeplacement() {
        return dx != 0 || dy != 0 || dz != 0;
    }

    /**
     * Recherche la commande de déplacement correspondant au vecteur unitaire donné.
     */
    public static ECommandeDrone trouverDeplacement(int dx, int dy, int dz) {
        for (ECommandeDrone commande : values()) {
            if (commande.estDeplacement() && commande.dx == dx && commande.dy == dy && commande.dz == dz) {
                return commande;
            }
        }
        throw new IllegalArgumentException("Aucune commande de déplacement pour (" + dx + ", " + dy + ", " + dz + ").");
    }
}
