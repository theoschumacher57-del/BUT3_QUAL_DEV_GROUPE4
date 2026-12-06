package modele;

public final class Position3D {

    private final int x;
    private final int y;
    private final int z;

    public Position3D(int x, int y, int z) {
        this.x = x;
        this.y = y;
        this.z = z;
    }

    public int getY() {
        return y;
    }

    public int getX() {
        return x;
    }

    public int getZ() {
        return z;
    }

    @Override
    public String toString() {
        return "(" + x + ", " + y + ", " + z + ")";
    }

    @Override
    public boolean equals(Object autre){
        if (this == autre){
            return true;
        }
        if (!(autre instanceof Position3D)){
            return false;
        }
        Position3D position = (Position3D) autre;
        return x == position.x && y == position.y && z == position.z;
    }

    @Override
    public int hashCode(){
        return 31 * (31 * x + y) + z;
    }
}
