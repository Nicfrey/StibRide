package atlg4.g52275.presenter;

import atlg4.g52275.exception.RepositoryException;
import atlg4.g52275.model.FavoritesDto;
import atlg4.g52275.model.Model;
import atlg4.g52275.model.StationsDto;
import atlg4.g52275.model.dp.Observer;
import atlg4.g52275.view.FxmlController;

import java.util.Optional;

/**
 * Design Patter Presenter for this project
 *
 * @author 52275
 */
public class Presenter implements Observer {

    /**
     * the model of the project that contains the methods used
     */
    private final Model model;
    /**
     * the view of the project
     */
    private final FxmlController view;

    /**
     * Create an new instance of Presenter
     *
     *  @param model the model of the project that contains the methods used
     * @param view the view of the project
     */
    public Presenter(Model model, FxmlController view) {
        this.model = model;
        this.view = view;
        this.model.registerObserver(this);
    }

    /**
     * Search the shortestPath from the origin station to the destination station and show it to the user
     *
     * @param origin the origin station of the path
     * @param destination the destination station of the path
     */
    public void search(StationsDto origin, StationsDto destination){
        this.view.printToTable(this.model.calculateShortestPathFromSource(origin.getKey()).getNodeWithIdStation(destination.getKey()));
    }

    /**
     * Tells to the view to show 2 buttons to the user
     */
    public void favoriteChange(){
        this.view.changeFavorite();
    }

    /**
     * Tells to the view to refresh all the comboBox of the project with the data in database
     *
     * @throws RepositoryException if the access of the database fails
     */
    public void refreshAll() throws RepositoryException{
        this.view.refreshAll(this.model.getAllStations(),this.model.getAllFavorite());
    }

    @Override
    public void update() {
        try {
            this.view.refreshFavorite(this.model.getAllFavorite());
        } catch (RepositoryException e){
            e.printStackTrace();
        }
    }

    /**
     * Quit the program with the status 0
     */
    public void quit() {
        System.exit(0);
    }

    /**
     * Show to the user the shortest path of the favorite travel and replace all of the comboBox with the right data
     *
     * @param favorite the favorite travel to be shown
     */
    public void printFavorite(FavoritesDto favorite) {
        try {
            this.view.printFavorite(this.model.getStation(favorite.getOrigin()),this.model.getStation(favorite.getDestination()));
            this.view.printToTable(this.model.calculateShortestPathFromSource(this.model.getStation(favorite.getOrigin()).getKey())
                    .getNodeWithIdStation(favorite.getDestination()));
        } catch (RepositoryException e) {
            this.view.printError(e.getMessage());
        }
    }

    /**
     * Tells to the model to delete the favorite to the database
     *
     * @param favorite the favorite travel we want to delete
     */
    public void deleteFavorite(FavoritesDto favorite){
        if(this.view.showConfirmationAlert("Voulez vous vraiment supprimer ce favori ?")){
            try {
                this.model.deleteFavorite(favorite);
            } catch (RepositoryException e) {
                e.printStackTrace();
            }
        }
    }

    /**
     * Add a new Favorite to the database. If the name of the favorite already exists, he is just modified
     *
     * @param favorite the favorite selected by the user (or not)
     * @param origin the origin station of the travel
     * @param destination the destination station of the travel
     */
    public void addFavorite(FavoritesDto favorite, StationsDto origin, StationsDto destination){
        String inputDialog = "";
        if(favorite != null) {
            inputDialog = favorite.getName();
        }
        if (origin == null || destination == null) {
            this.view.printError("Une ou plusieurs selections n'ont aucune valeurs");
        } else {
            Optional<String> result = this.view.printAndResultDialog(inputDialog);
            if(result.isPresent()) {
                try {
                    FavoritesDto favoritesDto = new FavoritesDto(0, result.get(), origin.getKey(), destination.getKey());
                    if (this.model.favoriteExistWithName(favoritesDto)) {
                        if (this.view.showConfirmationAlert("Un favori du même nom existe déjà. Voulez vous le remplacer ?")) {
                            System.out.println(favoritesDto);
                            favoritesDto = changeValueFavorite(favoritesDto);
                            this.model.addFavorite(favoritesDto);
                        }
                    } else {
                        this.model.addFavorite(favoritesDto);
                    }
                } catch (RepositoryException e){
                    this.view.printError(e.getMessage());
                }
            }
        }
    }

    /**
     * Change the value of the selected favorite with the right ones
     *
     * @param favoritesDto the favorite with the right values
     * @return the favorite with the right index and right values
     * @throws RepositoryException if the access to the database is denied
     */
    private FavoritesDto changeValueFavorite(FavoritesDto favoritesDto) throws RepositoryException{
        FavoritesDto favDto = this.model.getWithName(favoritesDto);
        favDto.setOrigin(favoritesDto.getOrigin());
        favDto.setDestination(favoritesDto.getDestination());
        return favDto;
    }
}
