package hw4;

import api.Point;
import api.PositionVector;
import api.PointPair;
/**
 * Link that connects to a single path and does nothing.
 * Used to terminate a track path.
 * 
 * @author Rais Tefiku
 */
public class DeadEndLink extends AbstractLink {

    /**
     * Constructs a DeadEndLink with no real connections.
     */
    public DeadEndLink() {
        super();
        // Add a dummy PointPair with nulls to satisfy AbstractLink structure
        getConnections().add(new PointPair(null, null));
    }

    /**
     * Always returns null; this link has no valid connected point.
     */
    @Override
    public Point getConnectedPoint(Point point) {
        return null;
    }

    /**
     * Does nothing; trains cannot move through this link.
     */
    @Override
    public void shiftPoints(PositionVector position) {
    }
}