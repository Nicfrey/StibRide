package atlg4.g52275.model;

import atlg4.g52275.exception.RepositoryException;
import atlg4.g52275.model.dp.Observable;
import atlg4.g52275.model.dp.Observer;
import atlg4.g52275.model.graph.Graph;
import atlg4.g52275.model.graph.Node;
import atlg4.g52275.repository.FavoritesRepository;
import atlg4.g52275.repository.StationsRepository;
import atlg4.g52275.repository.StopsRepository;

import java.util.ArrayList;
import java.util.List;

/**
 * Class that gives all the necessary methods for the controller to work
 *
 * @author 52275
 */
public class Model implements Observable {

    /**
     * The repository of Favorites
     */
    private final FavoritesRepository favRep;
    /**
     * The list of Observers (in this project, there is one observer)
     */
    private final List<Observer> observers;
    /**
     * The repository of Stops
     */
    private final StopsRepository stopsRep;
    /**
     * The repository of Stations
     */
    private final StationsRepository stationsRep;

    /**
     * Constructor of class Model
     */
    public Model(){
        this.favRep = new FavoritesRepository();
        this.stationsRep = new StationsRepository();
        this.stopsRep = new StopsRepository();
        this.observers = new ArrayList<>();
    }

    /**
     * Methods that return the graph of Stib Metro lines
     * @return graph of metro stib
     */
    private Graph populateGraph() {
        Graph graph = new Graph();
        try {
            int idStationPrevious = 0;
            // Populate graph and add Lines
            for(StopsDto stops : getAllStops()) {
                int idStation = stops.getIdStation();
                int idLine = stops.getIdLine();
                int idOrder = stops.getIdOrder();
                if(nodeExist(graph, idStation)){
                    int index = getNodeIndex(graph, idStation);
                    graph.getNodes().get(index).addLine(idLine);
                } else {
                    Node node = new Node(idStation, getStation(idStation).getName());
                    node.addLine(stops.getIdLine());
                    graph.addNode(node);
                }
                // Add Adjacent to nodes
                if(idStationPrevious != 0 && idOrder != 1) {
                    int indexCurrent = getNodeIndex(graph, idStation);
                    int indexPrevious = getNodeIndex(graph, idStationPrevious);
                    graph.getNodes().get(indexPrevious).addAdjacent(graph.getNodes().get(indexCurrent));
                    graph.getNodes().get(indexCurrent).addAdjacent(graph.getNodes().get(indexPrevious));
                }
                idStationPrevious = idStation;
            }
        } catch (RepositoryException e){
            e.printStackTrace();
        }

        return graph;
    }

    /**
     * Method that get the index of node with the id of the station in a graph
     * @param graph the graph (of stib in this project)
     * @param idStation the id of the Station
     * @return index of node
     */
    private int getNodeIndex(Graph graph, int idStation) {
        if(!nodeExist(graph,idStation)){
            throw new IllegalArgumentException("Node does not exist");
        }
        int i = 0;
        boolean found = false;
        while(i < graph.getNodes().size() && !found){
            if( graph.getNodes().get(i).getIdStation() == idStation ){
                found = true;
            } else {
                i++;
            }
        }
        return i;
    }

    /**
     * Method that return if the node with the id of the station exist in the graph or not
     * @param graph the graph (of stib in this project)
     * @param idStation the id of the Station
     * @return false if the node doesn't exist
     */
    private boolean nodeExist(Graph graph, int idStation) {
        int i = 0;
        boolean result = false;
        while(i < graph.getNodes().size() && !result){
           if( graph.getNodes().get(i).getIdStation() == idStation ){
               result = true;
           } else {
               i++;
           }
        }
        return result;
    }

    /**
     * Add a given favorite into the database with the repository attribute of Favorite
     * @param favDto favorite we want to add
     * @throws RepositoryException if we can't reach the database
     */
    public void addFavorite(FavoritesDto favDto) throws RepositoryException {
        favRep.add(favDto);
        notifyObservers();
    }

    /**
     * Get all object Favorite from the database with the repository of Favorite
     * @return all object from Favorite
     * @throws RepositoryException if we can't reach the database
     */
    public List<FavoritesDto> getAllFavorite() throws RepositoryException {
        return favRep.getAll();
    }

    /**
     * Says if the favorite given in parameter exists in the database with the repository of Favorite
     * @param favoritesDto favorite given
     * @return true if favoritesDto exist in the database
     * @throws RepositoryException if we can't reach the database
     */
    public boolean favoriteExistWithName(FavoritesDto favoritesDto) throws RepositoryException {
        return favRep.containsName(favoritesDto.getName());
    }

    /**
     * Get the object Favorite with the unique name of the object given in parameter
     * @param favoritesDto favorite given
     * @return the object favorite with the right name
     * @throws RepositoryException if we can't reach the database or if the object does not exist
     */
    public FavoritesDto getWithName(FavoritesDto favoritesDto) throws RepositoryException{
        return favRep.getWithName(favoritesDto.getName());
    }

    /**
     * Get all the object from Stations in the database with the repository
     * @return List of Station in the database
     * @throws RepositoryException if we can't reach the database
     */
    public List<StationsDto> getAllStations() throws RepositoryException {
        return stationsRep.getAll();
    }

    @Override
    public void registerObserver(Observer obs) {
        if(!this.observers.contains(obs))
            this.observers.add(obs);
    }

    @Override
    public void removeObserver(Observer obs) {
        this.observers.remove(obs);
    }

    @Override
    public void notifyObservers() {
        for(Observer obs : this.observers){
            obs.update();
        }
    }

    /**
     * Get the Station in the database that has the id given in parameter with the repository
     * @param key the id of the station given
     * @return object station with the right id
     * @throws RepositoryException if we can't reach the database
     */
    public StationsDto getStation(int key) throws RepositoryException{
        return this.stationsRep.get(key);
    }

    /**
     * Delete the object favorite given in the database with the repository
     * @param favPicked the favorite that wants to be deleted
     * @throws RepositoryException if we can't reach the database or if the element does not exist in the database
     */
    public void deleteFavorite(FavoritesDto favPicked) throws RepositoryException{
        if(favRep.contains(favPicked.getKey())){
            favRep.remove(favPicked.getKey());
            notifyObservers();
        } else {
            throw new RepositoryException("Element does not exist");
        }
    }

    /**
     * Get all the object Stops from the database with the repository
     * @return List of object Stops
     * @throws RepositoryException if we can't reach the database
     */
    public List<StopsDto> getAllStops() throws RepositoryException{
        return stopsRep.getAll();
    }

    /**
     * Compute the shortest path of every station beginning with the origin given in parameter
     * @param idStationOrigin the origin station we want to compute
     * @return the graph with all shortest path for the station
     */
    public Graph calculateShortestPathFromSource(int idStationOrigin){
        Graph temp = populateGraph();
        Dijkstra.calculateShortestPathFromSource(temp.getNodeWithIdStation(idStationOrigin));
        for(Node node : temp.getNodes()){
            System.out.println("Shortest path to Node : " + node + " = " + node.getShortestPath().toString());
        }
        System.out.println();
        return temp;
    }
}
