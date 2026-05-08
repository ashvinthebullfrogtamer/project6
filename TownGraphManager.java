import java.util.*;
import java.io.*;

public class TownGraphManager implements TownGraphManagerInterface {

	private Graph townNetwork = new Graph();
/**
 * 
 */
	@Override
	public boolean addRoad(String town1, String town2, int weight, String roadName) {

		Town startTown = new Town(town1);
		Town endTown = new Town(town2);

		townNetwork.addVertex(startTown);
		townNetwork.addVertex(endTown);

		Road result = townNetwork.addEdge(startTown, endTown, weight, roadName);

		if (result != null) {
			return true;
		} else {
			return false;
		}
	}
/**
 * 
 * @param file
 * @throws FileNotFoundException
 * @throws IOException
 */
	public void populateTownGraph(File file) throws FileNotFoundException, IOException {
		if (!file.exists()) {
			throw new FileNotFoundException();
		}

		Scanner fileScanner = new Scanner(file);

		while (fileScanner.hasNextLine()) {
			String currentLine = fileScanner.nextLine();

			String[] firstSplit = currentLine.split(";");

			String[] roadInfo = firstSplit[0].split(",");
			String nameOfRoad = roadInfo[0];
			int distance = Integer.parseInt(roadInfo[1]);

			String townA = firstSplit[1];
			String townB = firstSplit[2];

			addRoad(townA, townB, distance, nameOfRoad);
		}

		fileScanner.close();
	}
/**
 * 
 */
	@Override
	public String getRoad(String town1, String town2) {
		Town t1 = new Town(town1);
		Town t2 = new Town(town2);

		Road foundRoad = townNetwork.getEdge(t1, t2);

		if (foundRoad == null) {
			return null;
		} else {
			return foundRoad.getName();
		}
	}
/**
 * 
 */
	@Override
	public boolean addTown(String x) {
		Town newTown = new Town(x);
		boolean wasAdded = townNetwork.addVertex(newTown);
		return wasAdded;
	}
/**
 * 
 */
	@Override
	public boolean containsTown(String x) {
		Town checkTown = new Town(x);
		return townNetwork.containsVertex(checkTown);
	}
	public Town getTown(String name) {
	    Town target = new Town(name);
	    for (Town t : townNetwork.vertexSet()) {
	        if (t.equals(target)) {
	            return t;
	        }
	    }
	    return null;
	}
	/**
	 * 
	 */
	@Override
	public boolean containsRoadConnection(String town1, String town2) {
		Town t1 = new Town(town1);
		Town t2 = new Town(town2);
		return townNetwork.containsEdge(t1, t2);
	}
/**
 * 
 */
	@Override
	public boolean deleteRoadConnection(String town1, String town2, String road) {
		Town t1 = new Town(town1);
		Town t2 = new Town(town2);

		Road existingRoad = townNetwork.getEdge(t1, t2);

		if (existingRoad == null) {
			return false;
		}

		int weight = existingRoad.getWeight();

		Road deleted = townNetwork.removeEdge(t1, t2, weight, road);

		if (deleted != null) {
			return true;
		} else {
			return false;
		}
	}
/**
 * 
 */
	@Override
	public ArrayList<String> allRoads() {
		ArrayList<String> namesOnly = new ArrayList<>();
		Set<Road> roadSet = townNetwork.edgeSet();

		for (Road r : roadSet) {
			namesOnly.add(r.getName());
		}

		Collections.sort(namesOnly);
		return namesOnly;
	}
/**
 * 
 */
	@Override
	public boolean deleteTown(String x) {
		Town targetTown = new Town(x);
		return townNetwork.removeVertex(targetTown);
	}
/**
 * 
 */
	@Override
	public ArrayList<String> allTowns() {
		ArrayList<String> sortedTownNames = new ArrayList<>();
		Set<Town> townSet = townNetwork.vertexSet();

		for (Town t : townSet) {
			sortedTownNames.add(t.getName());
		}

		Collections.sort(sortedTownNames);
		return sortedTownNames;
	}
/**
 * 
 */
	@Override
	public ArrayList<String> getPath(String town1, String town2) {
		Town source = new Town(town1);
		Town destination = new Town(town2);

		ArrayList<String> shortestPath = townNetwork.shortestPath(source, destination);
		return shortestPath;
	}

}