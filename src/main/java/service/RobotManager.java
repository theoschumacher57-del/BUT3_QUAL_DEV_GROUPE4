package service;

import enumerations.EDeplacement;
import exceptions.DeplacementException;
import interfaces.IRobot;
import strategy.IDeplacementStrategy;
import strategy.TondeuseDeplacementStrategy;

/**
 * Contexte du pattern Strategy : délègue le déplacement à la stratégie.
 */
public class RobotManager {

    private final IRobot robot;
    private IDeplacementStrategy strategy;

    /** Par défaut : stratégie tondeuse (compatibilité avec l'existant). */
    public RobotManager(IRobot robot) {
        this(robot, new TondeuseDeplacementStrategy());
    }

    public RobotManager(IRobot robot, IDeplacementStrategy strategy) {
        if (robot == null) {
            throw new IllegalArgumentException("Le robot est obligatoire.");
        }
        if (strategy == null) {
            throw new IllegalArgumentException("La stratégie est obligatoire.");
        }
        this.robot = robot;
        this.strategy = strategy;
    }

    public void setStrategy(IDeplacementStrategy strategy) {
        if (strategy == null) {
            throw new IllegalArgumentException("La stratégie est obligatoire.");
        }
        this.strategy = strategy;
    }

    public void deplacement(EDeplacement deplacement) throws DeplacementException {
        strategy.deplacer(robot, deplacement);
    }
}
