package hw4;

import java.util.ArrayList;
import java.util.List;

import api.Crossable;
import api.Point;
import api.PointPair;
import api.PositionVector;

/**
 * Models a link between paths. Implements crossable extending traversable.
 * Stores connection logic shared across link types.
 * 
 * @author Rais Tefiku
 */
public abstract class AbstractLink implements Crossable {
	private List<PointPair> connections;
	private boolean occupied;
	
	/**
     * Constructs an AbstractLink with an empty connection list.
     */
	public AbstractLink() {
        connections = new ArrayList<>();
        occupied = false;
    }
	
	/**
     * Returns the point connected to the given point, or null if not connected.
     *
     * @param point the point to search
     * @return connected point or null
     */
    @Override
	public Point getConnectedPoint(Point point) {
		for (PointPair pair : connections) {
			if (point.equals(pair.getPointA())) {
				return pair.getPointB();
			}
			else if (point.equals(pair.getPointB())) {
				return pair.getPointA();
			}
		}
		return null;
	}
	
    /**
     * Sets the crossing as occupied when a train enters.
     */
    @Override
	public void trainEnteredCrossing() {
		occupied = true;
	}
	
    /**
     * Marks the crossing as unoccupied when a train exits.
     */
    @Override
	public void trainExitedCrossing() {
		occupied = false;
	}
	
    /**
     * Returns the number of connection pairs (interpreted as number of paths).
     * 
     * @return number of paths connected
     */
    @Override
	public int getNumPaths() {
		return connections.size();
	}
    
    /**
     * Returns the list of connections.
     * Protected to allow access in subclasses while keeping the field private.
     * 
     * @return list of point connections
     */
    protected List<PointPair> getConnections() {
        return connections;
    }
	
    /**
     * Shifts the train from one path to another. Must be implemented by subclasses.
     * 
     * @param position the current train position
     */
    @Override
	public abstract void shiftPoints(PositionVector position);

}
