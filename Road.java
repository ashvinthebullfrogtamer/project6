import java.util.*;

public class Road implements Comparable<Road> {
	
    private Town beginning;
    private Town end;
    private int distance;
    private String name;
/**
 * 
 * @param start
 * @param end
 * @param distance
 * @param name
 */
    public Road(Town start, Town end, int distance, String name) {
        this.beginning = start;
        this.end = end;
        this.distance = distance;
        this.name = name;
    }
/**
 * 
 * @param start
 * @param end
 * @param name
 */
    public Road(Town start, Town end, String name) {
        this(start, end, 1, name);
    }
    /**
     * 
     * @return
     */
    public String getName() {
    	return name;
    	}
    /**
     * 
     * @return
     */
    public Town getDestination() {
    	return end;
    	}
    /**
     * 
     * @return
     */
    public Town getSource() { 
    	return beginning;
    	}
    /**
     * 
     * @return
     */
    public int getWeight() { 
    	return distance;
    	}
    /**
     * 
     * @param town
     * @return
     */
    public boolean contains(Town town) {
        return (beginning.equals(town) || end.equals(town)); // if it starts or ends from that town
    }
/**
 * 
 */
    @Override
    public boolean equals(Object obj) {
        if (!(obj instanceof Road)) return false;
        Road other = (Road) obj;
    
        return  (beginning.equals(other.end) && end.equals(other.beginning)) || (beginning.equals(other.beginning) && end.equals(other.end));
    }

    

    @Override
    public String toString() {
        return name + " goes from " + beginning + " to " + end + " which is " + distance + " miles";
    }

    @Override
    public int compareTo(Road o) {
        return this.name.compareTo(o.name);
    }
}