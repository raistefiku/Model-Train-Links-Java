package hw4;

import api.Point;
import api.PointPair;
import api.PositionVector;

/**
 * A link that connects exactly two endpoints.
 * Allows traversal between the two.
 * 
 * @author Rais Tefiku
 */
public class CouplingLink extends AbstractLink {
	private Point pointA;
	private Point pointB;
	
	/**
     * Constructs a CouplingLink between two points.
     * 
     * @param a one endpoint
     * @param b the other endpoint
     */
	public CouplingLink(Point a, Point b) {
		super();
		getConnections().add(new PointPair(a, b));
	}
	
	/**
     * Returns the connected point if input matches one of the endpoints; null otherwise.
     * 
     * @param point the point to check
     * @return the connected point or null
     */
	@Override
	public Point getConnectedPoint(Point point) {
		if (point.equals(pointA)) {
			return pointB;
		}
		else if (point.equals(pointB)) {
			return pointA;
		}
		else {
			return null;
		}
	}
	/**
     * Shifts the train to the other path, updating the PositionVector accordingly.
     * 
     * @param position the train's current position
     */
	@Override
	public void shiftPoints(PositionVector position) {
		Point current = position.getPointB();
		Point next = getConnectedPoint(current);
		if (next != null) {
			position.setPointA(next);
			position.setPointB(next.getPath().getPointByIndex(next.getPointIndex() + 1));
		}
	}
	
	public void trainEnteredCrossing() {
		
	}
	/**
     * Returns the number of paths connected, which is 2.
     * 
     * @return 2
     */
	@Override
	public int getNumPaths() {
		return 2;
	}

}
