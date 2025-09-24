package hw4;

import api.Point;
import api.PointPair;
import api.PositionVector;

/**
 * Link that can switch between straight and turn connections.
 * Inherits logic from AbstractLink.
 * 
 * @author Rais Tefiku
 */
public class SwitchLink extends AbstractLink {
	private boolean turnMode;
	
	/**
     * Constructs a SwitchLink with three connected endpoints.
     * 
     * @param a first endpoint
     * @param b second endpoint
     * @param c third endpoint
     */
	public SwitchLink(Point a, Point b, Point c) {
        super();
        getConnections().add(new PointPair(a, b));
        getConnections().add(new PointPair(a, c));
        getConnections().add(new PointPair(b, c));
        turnMode = false;
    }
	
	/**
     * Sets the mode of the switch.
     * 
     * @param turn true to use turn connection, false for straight
     */
	public void setTurn(boolean turn) {
		this.turnMode = turn;
	}
	
	/**
     * Moves the train using either the straight or turn connection.
     * 
     * @param position the current train position
     */
    @Override
	public void shiftPoints(PositionVector position) {
        Point current = position.getPointB();
        PointPair pair = turnMode ? getConnections().get(1) : getConnections().get(0);
        Point next = null;

        if (current.equals(pair.getPointA())) {
            next = pair.getPointB();
        } 
        else if (current.equals(pair.getPointB())) {
            next = pair.getPointA();
        }
        if (next != null) {
            position.setPointA(next);
            position.setPointB(next.getPath().getPointByIndex(next.getPointIndex() + 1));
        }
        
    }

}
