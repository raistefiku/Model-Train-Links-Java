package hw4;

import java.util.HashMap;
import java.util.Map;

import api.Point;
import api.PointPair;
import api.PositionVector;

/**
 * Link with multiple point pair connections that can be switched dynamically.
 * Inherits logic from AbstractLink.
 * Switch active connection pairs using a mapping by index.
 * 
 * @author Rais Tefiku
 */
public class MultiSwitchLink extends AbstractLink{
	
	private Map<Integer, PointPair> activeConnections;
	
	/**
     * Constructs a MultiSwitchLink with the given initial connection pairs.
     * 
     * @param pairs an array of PointPairs
     */
	public MultiSwitchLink(PointPair[] pairs) {
        super();
        activeConnections = new HashMap<>();
        for (int i = 0; i < pairs.length; i++) {
        	getConnections().add(pairs[i]);
            activeConnections.put(i, pairs[i]);
        }
        
    }
	
	/**
     * Sets a new active connection at the given index.
     * 
     * @param newPair the new PointPair to use
     * @param index the index to override
     */
	public void switchConnection(PointPair newPair, int index) {
        activeConnections.put(index, newPair);
    }
	
	/**
     * Moves the train along the currently active connection (if any matches the current point).
     * 
     * @param position the train's current position
     */
    @Override
	public void shiftPoints(PositionVector position) {
        Point current = position.getPointB();
        for (PointPair pair : activeConnections.values()) {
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
