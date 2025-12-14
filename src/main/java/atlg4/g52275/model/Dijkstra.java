package atlg4.g52275.model;

import atlg4.g52275.model.graph.Node;

import java.util.HashSet;
import java.util.LinkedList;
import java.util.Map;
import java.util.Set;

/**
 * Class that gives static methods of Dijkstra algorithms
 *
 * @author 52275
 */
public class Dijkstra {

    /**
     * Compute the shortest path of every station beginning with the origin given in parameter
     *
     * @param source the origin Node we want to compute
     */
    public static void calculateShortestPathFromSource(Node source){
        source.setDistance(0);

        Set<Node> settledNodes = new HashSet<>();
        Set<Node> unsettledNodes = new HashSet<>();

        unsettledNodes.add(source);

        while (unsettledNodes.size() != 0) {
            Node currentNode = getLowestDistanceNode(unsettledNodes);
            unsettledNodes.remove(currentNode);
            for (Map.Entry< Node, Integer> adjacencyPair:
                    currentNode.getAdjacentNodes().entrySet()) {
                Node adjacentNode = adjacencyPair.getKey();
                Integer edgeWeight = adjacencyPair.getValue();
                if (!settledNodes.contains(adjacentNode)) {
                    calculateMinimumDistance(adjacentNode, edgeWeight, currentNode);
                    unsettledNodes.add(adjacentNode);
                }
            }
            settledNodes.add(currentNode);
        }
    }

    /**
     * Compute the minimum distance between the adjacentNode and the currentNode
     *
     * @param adjacentNode the node adjacent to the current node
     * @param edgeWeight the value distance of the adjacent node
     * @param currentNode the current node we want to compute
     */
    private static void calculateMinimumDistance(Node adjacentNode, Integer edgeWeight, Node currentNode) {
        Integer sourceDistance = currentNode.getDistance();
        if(sourceDistance + edgeWeight <= adjacentNode.getDistance()){
            adjacentNode.setDistance(sourceDistance + edgeWeight);
            LinkedList<Node> shortestPath = new LinkedList<>(currentNode.getShortestPath());
            shortestPath.add(currentNode);
            adjacentNode.setShortestPath(shortestPath);
        }
    }

    /**
     * Get the lowest distance node with the set given in parameter
     *
     * @param unsettledNodes the set of node
     * @return the node with the lowest distance
     */
    private static Node getLowestDistanceNode(Set<Node> unsettledNodes){
        Node lowestDistanceNode = null;
        int lowestDistance = Integer.MAX_VALUE;
        for(Node node : unsettledNodes){
            int nodeDistance = node.getDistance();
            if(nodeDistance < lowestDistance){
                lowestDistance = nodeDistance;
                lowestDistanceNode = node;
            }
        }
        return lowestDistanceNode;
    }
}
