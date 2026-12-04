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
        this.robot = robot;
        this.strategy = strategy;
    }

    public void setStrategy(IDeplacementStrategy strategy) {
        this.strategy = strategy;
    }

    public void deplacement(EDeplacement deplacement) throws DeplacementException {
        strategy.deplacer(robot, deplacement);
    }
}
