package enumerations;

public enum EDirection {

	NORTH("N", 0, -1), EAST("E", 1, 0), WEST("W", -1, 0), SOUTH("S", 0, 1);

	private final String code;
	private final int dx;
	private final int dy;

	EDirection(String code, int dx, int dy) {
		this.code = code;
		this.dx = dx;
		this.dy = dy;
	}

	protected String getCode() {
		return code;
	}

	public int getDx() {
		return dx;
	}

	public int getDy() {
		return dy;
	}

	/**
	 * @return la direction obtenue après un quart de tour à droite.
	 */
	public EDirection droite() {
		switch (this) {
		case NORTH:
			return EAST;
		case EAST:
			return SOUTH;
		case SOUTH:
			return WEST;
		default:
			return NORTH;
		}
	}

	/**
	 * @return la direction obtenue après un quart de tour à gauche.
	 */
	public EDirection gauche() {
		switch (this) {
		case NORTH:
			return WEST;
		case WEST:
			return SOUTH;
		case SOUTH:
			return EAST;
		default:
			return NORTH;
		}
	}

	/**
	 * @return la direction opposée (demi-tour).
	 */
	public EDirection oppose() {
		return this.droite().droite();
	}

}
