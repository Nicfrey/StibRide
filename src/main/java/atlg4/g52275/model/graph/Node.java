package atlg4.g52275.model.graph;

import java.util.*;

/**
 * Implementation of Node in the project StibRide
 *
 * @author 52275
 */
public class Node {

    /**
     * The default value for the distance of a node
     */
    private static final int DISTANCE_DEFAULT = 1;

    /**
     * The distance of a node
     */
    private Integer distance = Integer.MAX_VALUE;

    /**
     * The id of the station given to the node
     */
    private final int idStation;

    /**
     * The name of the station given to the node
     */
    private final String nameStation;

    /**
     * The list of lines for the current node
     */
    private final List<Integer> lines;

    /**
     * The shortest path to the node we want to travel
     */
    private List<Node> shortestPath;

    /**
     * All the nodes adjacent to the current
     */
    private final Map<Node, Integer> adjacentNodes;

    /**
     * Add Node adjacent to the list
     *
     * @param adjacent node added
     */
    public void addAdjacent(Node adjacent){
        adjacentNodes.put(adjacent,DISTANCE_DEFAULT);
    }

    /**
     * Create a new instance of Nodes
     *
     * @param idStation The id of the station given to the node
     * @param nameStation The name of the station given to the node
     */
    public Node(int idStation, String nameStation) {
        this.idStation = idStation;
        this.nameStation = nameStation;
        this.shortestPath = new LinkedList<>();
        this.adjacentNodes = new HashMap<>();
        this.lines = new ArrayList<>();
    }

    /**
     * Sets of the distance of the node
     *
     * @param distance the distance of the node
     */
    public void setDistance(Integer distance) {
        this.distance = distance;
    }

    /**
     * Return the id of the station given to the node
     *
     * @return the id of the station given to the node
     */
    public int getIdStation() {
        return idStation;
    }

    /**
     * Return the shortest path to the node we want to travel
     *
     * @return the shortest path to the node we want to travel
     */
    public List<Node> getShortestPath() {
        return shortestPath;
    }

    /**
     * Add a metro line that came across the station node
     *
     * @param line the line added
     */
    public void addLine(int line){
        lines.add(line);
    }

    /**
     * Return the list of lines for the current node
     *
     * @return the list of lines for the current node
     */
    public List<Integer> getLines() {
        return lines;
    }

    /**
     * Sets the shortest path to the node we want to travel
     *
     * @param shortestPath the shortest path to the node we want to travel
     */
    public void setShortestPath(List<Node> shortestPath) {
        this.shortestPath = shortestPath;
    }

    /**
     * Return the distance of the node
     *
     * @return the distance of the node
     */
    public Integer getDistance() {
        return distance;
    }

    /**
     * Return the adjacent nodes of the current node
     *
     * @return the adjacent nodes of the current node
     */
    public Map<Node, Integer> getAdjacentNodes() {
        return adjacentNodes;
    }

    /**
     * Return the name of the station of the node
     *
     * @return the name of the station of the node
     */
    public String getNameStation() {
        return nameStation;
    }

    @Override
    public String toString() {
        return "IdStation : " + idStation + " with name : " + nameStation;
    }
}
