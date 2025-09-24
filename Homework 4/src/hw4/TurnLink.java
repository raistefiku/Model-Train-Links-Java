package hw4;

import api.Point;
import api.PointPair;
import api.PositionVector;

/**
 * Link connecting three endpoints but always following a turn connection.
 * This class always uses the second connection.
 * Inherits logic from AbstractLink.
 * 
 * @author Rais Tefiku
 */
public class TurnLink extends AbstractLink {
	
	/**
     * Constructs a TurnLink with exactly three endpoints.
     * 
     * @param a first endpoint
     * @param b second endpoint
     * @param c third endpoint
     */
	public TurnLink(Point a, Point b, Point c) {
		super();
		getConnections().add(new PointPair(a, b)); 
		getConnections().add(new PointPair(a, c));  
		getConnections().add(new PointPair(b, c));
	}
	
	/**
     * Moves the train through the "turn" connection (second pair).
     * 
     * @param position the current train position
     */
    @Override
	public void shiftPoints(PositionVector position) {
        Point current = position.getPointB();
        PointPair pair = getConnections().get(1);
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
