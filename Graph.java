import java.util.*;

public class Graph implements GraphInterface<Town, Road> {
	private Map<Town, Integer> smallestDist;
	private Map<Town, Town> previous;
	private Set<Town> towns = new HashSet<>();
	private Set<Road> roads = new HashSet<>();

	/**
	 * 
	 */
	@Override
	public Road addEdge(Town beginning, Town end, int dist, String desc) {
		if (beginning == null || end == null) {
			throw new NullPointerException();
		}
		if (!towns.contains(beginning) || !towns.contains(end)) {
			throw new IllegalArgumentException();
		}
		Road road = new Road(beginning, end, dist, desc);
		roads.add(road);
		return road;
	}

	/**
	 * 
	 */
	@Override
	public Road getEdge(Town beginning, Town end) {
		for (Road r : roads) {
			if (r.contains(beginning) && r.contains(end)) {
				return r;
			}
		}
		return null;
	}

	/**
	 * 
	 */
	@Override
	public Set<Road> edgesOf(Town vertex) {
		if (vertex == null) {
			throw new NullPointerException();
		}
		if (!towns.contains(vertex)) {
			throw new IllegalArgumentException();
		}

		Set<Road> adjacentRoads = new HashSet<>();
		for (Road r : roads) {
			if (r.contains(vertex))
				adjacentRoads.add(r);
		}
		return adjacentRoads;
	}

	/**
	 * 
	 */
	@Override
	public boolean addVertex(Town x) {
		if (x == null) {
			throw new NullPointerException();
		}
		if (towns.contains(x)) {
			return false;
		}
		towns.add(x);
		return true;
	}

	/**
	 * 
	 */
	@Override
	public boolean containsEdge(Town beginning, Town end) {
		return (getEdge(beginning, end) != null);
	}

	/**
	 * 
	 */
	@Override
	public boolean containsVertex(Town v) {
		return towns.contains(v);
	}

	/**
	 * 
	 */
	@Override
	public Set<Road> edgeSet() {
		return roads;
	}

	/**
	 * 
	 */
	@Override
	public boolean removeVertex(Town x) {
		if (x == null || !towns.contains(x)) {
			return false;
		}
		ArrayList<Road> deletedRoad = new ArrayList<>();

		for (Road r : roads) {
			if (r.contains(x)) {
				deletedRoad.add(r);
			}
		}

		for (Road r : deletedRoad) {
			roads.remove(r);
		}

		towns.remove(x);
		return true;
	}

	@Override
	public Set<Town> vertexSet() {
		return towns;
	}

	/**
	 * 
	 */
	@Override
	public Road removeEdge(Town sourceVertex, Town destinationVertex, int weight, String description) {
		Road target = null;
		for (Road r : roads) {
			if (r.contains(sourceVertex) && r.contains(destinationVertex) && r.getWeight() == weight
					&& r.getName().equals(description)) {
				target = r;
				break;
			}
		}
		if (target != null) {
			roads.remove(target);
		}
		return target;
	}

	/**
	 * 
	 */
	@Override
	public void dijkstraShortestPath(Town sourceVertex) {
		smallestDist = new HashMap<>();
		previous = new HashMap<>();
		Set<Town> unvisited = new HashSet<>(towns);

		for (Town town : towns) {
			smallestDist.put(town, Integer.MAX_VALUE); // for dikstras we need max value of int instead of infinity
			previous.put(town, null);
		}

		smallestDist.put(sourceVertex, 0);

		while (!unvisited.isEmpty()) {

			Town current = null;
			int minDistance = Integer.MAX_VALUE;

			for (Town t : unvisited) {
				if (smallestDist.get(t) < minDistance) {
					minDistance = smallestDist.get(t);
					current = t;
				}
			}

			if (current == null) {
				break;

			}

			unvisited.remove(current);

			for (Road road : edgesOf(current)) {
				Town neighbor = null;
				if (road.getSource().equals(current)) {

					neighbor = road.getDestination();
				} else {

					neighbor = road.getSource();
				}

				if (unvisited.contains(neighbor)) {
					int distanceThroughCurrent = smallestDist.get(current) + road.getWeight();

					if (distanceThroughCurrent < smallestDist.get(neighbor)) {
						smallestDist.put(neighbor, distanceThroughCurrent);
						previous.put(neighbor, current);
					}

				}

			}

		}
	}

	/**
	 * 
	 */
	@Override
	public ArrayList<String> shortestPath(Town startVertex, Town endVertex) {
		dijkstraShortestPath(startVertex);
		ArrayList<String> route = new ArrayList<>();
		Town x = endVertex;

		while (x != null && !x.equals(startVertex)) {
			Town parentTown = previous.get(x);
			if (parentTown == null) {

				break;
			}

			Road connection = getEdge(parentTown, x);

			route.add(0, parentTown.getName() + " through " + connection.getName() + " which goes to  " + x.getName()
					+ " which is " + connection.getWeight() + " miles away");

			x = parentTown;
		}

		return route;
	}
}