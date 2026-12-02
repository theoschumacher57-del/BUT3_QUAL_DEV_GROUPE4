package enumerations;

public enum EDirection {

	NORTH("N"), EAST("E"), WEST("W"), SOUTH("S");

	private final String code;

	protected String getCode() {
		return code;
	}

	EDirection(String code) {
		this.code = code;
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
