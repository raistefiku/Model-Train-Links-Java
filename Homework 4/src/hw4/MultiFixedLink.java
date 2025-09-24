package hw4;

import api.Point;
import api.PointPair;
import api.PositionVector;

/**
 * Link with multiple fixed connections between endpoints.
 * Inherits logic from AbstractLink.
 * Does not change behavior after construction.
 * 
 * @author Rais Tefiku
 */
public class MultiFixedLink extends AbstractLink{
	
	/**
     * Constructs a MultiFixedLink using the given array of PointPairs.
     * 
     * @param pairs an array of point connections
     */
	public MultiFixedLink(PointPair[] pairs) {
        super();
        for (PointPair pair : pairs) {
        	getConnections().add(pair);
        }
    }
	
	/**
     * Moves the train along the correct connection, if one exists.
     * 
     * @param position the train's position vector
     */
    @Override
	public void shiftPoints(PositionVector position) {
        Point current = position.getPointB();
        for (PointPair pair : getConnections()) {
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
                return;
            }
            
        }
        
    }

}
