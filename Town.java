import java.util.*;

public class Town implements Comparable<Town> {
    private String name;
/**
 * 
 * @param name
 */
    public Town(String name) {
        this.name = name;
    }

/**
 * 
 * @param templateTown
 */
    public Town(Town templateTown) {
        this.name = templateTown.name;
    }
/**
 * 
 */
    @Override
    public int compareTo(Town o) {
        return this.name.compareTo(o.getName());
    }
/**
 * 
 */
    @Override
    public String toString() {
        return name;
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
     */
    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (obj == null || getClass() != obj.getClass()) return false;
        Town other = (Town) obj;
        return this.name.equals(other.name);
    }

   
/**
 * 
 */
    @Override
    public int hashCode() {
        return name.hashCode();
    }

   
}