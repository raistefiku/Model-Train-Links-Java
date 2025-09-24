package hw4;

import api.Point;
import api.PointPair;
import api.PositionVector;

/**
 * Link connection three endpoints but always following a single fixed path.
 * Inherits logic from AbstractLink.
 * 
 * Always traverses the first PointPair added
 * 
 * @author Rais Tefiku
 */
public class StraightLink extends AbstractLink {

    /**
     * Constructs a StraightLink with exactly three endpoints, 
     * but only the first pair is used for traversal.
     * 
     * @param a first endpoint
     * @param b second endpoint (forms the straight connection with a)
     * @param c third endpoint (not used in traversal, but still a connected point)
     */
    public StraightLink(Point a, Point b, Point c) {
        super();
        getConnections().add(new PointPair(a, b));  // This is the one used for shiftPoints()
        getConnections().add(new PointPair(a, c));  // Not used for movement
        getConnections().add(new PointPair(b, c));  // Not used for movement
    }

    /**
     * Moves the train through the fixed straight connection.
     * 
     * @param position the current train position
     */
    @Override
    public void shiftPoints(PositionVector position) {
    	Point current = position.getPointB();
    	PointPair pair = getConnections().get(0);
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
