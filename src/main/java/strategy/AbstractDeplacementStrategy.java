package strategy;

import java.util.EnumMap;
import java.util.Map;

import enumerations.EDeplacement;
import enumerations.EDirection;
import exceptions.DeplacementException;
import interfaces.IRobot;

public abstract class AbstractDeplacementStrategy implements IDeplacementStrategy {

    @FunctionalInterface
    protected interface ActionDeplacement {
        void executer(IRobot robot, EDeplacement deplacement) throws DeplacementException;
    }

    private final Map<EDeplacement, ActionDeplacement> actions = new EnumMap<>(EDeplacement.class);

    protected AbstractDeplacementStrategy() {
        enregistrerAction(EDeplacement.A, (robot, dep) -> avancer(robot, dep.getNombreCases()));
        enregistrerAction(EDeplacement.D, (robot, dep) -> robot.setSens(robot.getSens().droite()));
        enregistrerAction(EDeplacement.G, (robot, dep) -> robot.setSens(robot.getSens().gauche()));
    }

    protected final void enregistrerAction(EDeplacement deplacement, ActionDeplacement action) {
        if (deplacement == null || action == null) {
            throw new IllegalArgumentException("Le déplacement et son action sont obligatoires.");
        }
        actions.put(deplacement, action);
    }

    @Override
    public void deplacer(IRobot robot, EDeplacement deplacement) throws DeplacementException {
        if (robot == null) {
            throw new IllegalArgumentException("Le robot est obligatoire.");
        }
        ActionDeplacement action = deplacement == null ? null : actions.get(deplacement);
        if (action != null) {
            action.executer(robot, deplacement);
        }
    }

    private void avancer(IRobot robot, int nombreCases) throws DeplacementException {
        EDirection sens = robot.getSens();
        int x = robot.getCaseFinale().getX() + sens.getDx() * nombreCases;
        int y = robot.getCaseFinale().getY() + sens.getDy() * nombreCases;
        appliquerDeplacement(robot, x, y);
    }

    protected abstract void appliquerDeplacement(IRobot robot, int x, int y) throws DeplacementException;
}
