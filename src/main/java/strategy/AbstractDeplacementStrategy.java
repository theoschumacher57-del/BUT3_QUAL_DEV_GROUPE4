package strategy;

import enumerations.EDeplacement;
import exceptions.DeplacementException;
import interfaces.IRobot;

public abstract class AbstractDeplacementStrategy implements IDeplacementStrategy{

    @Override
    public void deplacer(IRobot robot, EDeplacement deplacement) throws DeplacementException
    {
        switch(deplacement)
        {
            case A:
                avancer(robot);
                break;
            case D:
                robot.setSens(robot.getSens().droite());
                break;
            case G:
                robot.setSens(robot.getSens().gauche());
                break;
            default:
                break;
        }
    }

    private void avancer(IRobot robot) throws DeplacementException
    {
        int x = robot.getCaseFinale().getX();
        int y = robot.getCaseFinale().getY();
        switch(robot.getSens())
        {
            case NORTH:
                y = y - 1;
                break;
            case EAST:
                x = x + 1;
                break;
            case WEST:
                x = x - 1;
                break;
            case SOUTH:
                y = y + 1;
                break;
            default:
                break;
        }
        appliquerDeplacement(robot, x, y);
    }

    protected abstract void appliquerDeplacement(IRobot robot, int x, int y) throws DeplacementException;
}
