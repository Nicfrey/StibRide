package atlg4.g52275.model.graph;

import java.util.ArrayList;
import java.util.List;

/**
 * Implementation of Graph in java for the project StibRide
 *
 * @author 52275
 */
public class Graph {

    /**
     * The list of node in the graph
     */
    private final List<Node> nodes;

    /**
     * Create a new instance of Graph
     */
    public Graph() {
        this.nodes = new ArrayList<>();
    }

    /**
     * Add a new Node into the attribute <code>nodes</code>
     * @param node the node we want to add
     */
    public void addNode(Node node){
        nodes.add(node);
    }

    /**
     * Return the list of nodes in the graph
     *
     * @return list of nodes in the graph
     */
    public List<Node> getNodes() {
        return nodes;
    }

    /**
     * Return the node that has as attribute idStation the value given
     * @param idStation the value given
     *
     * @return the node that has as attribute idStation <code>idStation</code> given
     */
    public Node getNodeWithIdStation(int idStation){
        int i = 0;
        boolean found = false;
        Node result = null;
        while(i < nodes.size() && !found){
            if(nodes.get(i).getIdStation() == idStation){
                result = nodes.get(i);
                found = true;
            }
            i++;
        }
        return result;
    }

    @Override
    public String toString() {
        StringBuilder out = new StringBuilder();
        for(Node node : nodes){
            out.append("Node ").append(node.getIdStation()).append(" With Lines : ").append(node.getLines().toString()).append(" and Adjacent Node : ").append(node.getAdjacentNodes().toString()).append("\n");
        }
        return out.toString();
    }
}
