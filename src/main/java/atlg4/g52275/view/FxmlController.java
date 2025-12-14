package atlg4.g52275.view;

import atlg4.g52275.exception.RepositoryException;
import atlg4.g52275.model.FavoritesDto;
import atlg4.g52275.model.Model;
import atlg4.g52275.model.StationsDto;
import atlg4.g52275.model.graph.Node;
import atlg4.g52275.presenter.Presenter;
import javafx.collections.FXCollections;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.*;
import javafx.scene.control.cell.PropertyValueFactory;
import org.controlsfx.control.SearchableComboBox;

import java.net.URL;
import java.util.List;
import java.util.Optional;
import java.util.ResourceBundle;

/**
 * The view class of the project that load the main fxml file stib.fxml
 */
public class FxmlController implements Initializable {

    private Alert alertError;

    @FXML
    private MenuItem quitButton;

    @FXML
    private SearchableComboBox<StationsDto> originComboBox;

    @FXML
    private SearchableComboBox<StationsDto> destinationComboBox;

    @FXML
    private Button searchButton;

    @FXML
    private TableView<Node> tableRoute;

    @FXML
    private TableColumn<Node, String> stations;

    @FXML
    private TableColumn<Node, List<Integer>> lines;

    @FXML
    private SearchableComboBox<FavoritesDto> favoriteComboBox;

    @FXML
    private Button deleteFavoriteButton;

    @FXML
    private Button printFavoriteButton;

    @FXML
    private Button favButton;

    private Presenter presenter;

    @Override
    public void initialize(URL url, ResourceBundle resourceBundle) {
        deleteFavoriteButton.setVisible(false);
        printFavoriteButton.setVisible(false);
        stations.setCellValueFactory(new PropertyValueFactory<>("nameStation"));
        lines.setCellValueFactory(new PropertyValueFactory<>("lines"));
        tableRoute.setItems(FXCollections.observableArrayList());
        presenter = new Presenter(new Model(),this);
        try {
            presenter.refreshAll();
            eventHandler();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    private void eventHandler(){
        printFavoriteButton.setOnAction(event -> presenter.printFavorite(favoriteComboBox.getValue()));
        searchButton.setOnAction(event -> presenter.search(this.originComboBox.getValue(), this.destinationComboBox.getValue()));
        favoriteComboBox.setOnAction(event -> presenter.favoriteChange());
        quitButton.setOnAction(event -> presenter.quit());
        deleteFavoriteButton.setOnAction(event -> presenter.deleteFavorite(this.favoriteComboBox.getValue()));
        favButton.setOnAction(event -> presenter.addFavorite(favoriteComboBox.getValue(), originComboBox.getValue(),
                destinationComboBox.getValue()));
    }

    /**
     * Print to the tableView all the stations that the user has to came through
     *
     * @param endStation the station with all the data needed
     */
    public void printToTable(Node endStation) {
        tableRoute.getItems().clear();
        System.out.println("Value of origin : " + this.originComboBox.getValue());
        System.out.println("Value of origin : " + this.destinationComboBox.getValue());
        for (Node node : endStation.getShortestPath()) {
            tableRoute.getItems().add(node);
            System.out.println(node);
        }
        tableRoute.getItems().add(endStation);
        tableRoute.refresh();
    }

    /**
     * Show a new dialog and return the result
     *
     * @param favoriteName the name of the favorite selected (or not)
     * @return the name given by the user (or not)
     */
    public Optional<String> printAndResultDialog(String favoriteName){
        TextInputDialog dialog = new TextInputDialog(favoriteName);
        dialog.setTitle("Enregistrez un favori");
        dialog.setHeaderText("Enregistrez un favori");
        dialog.setContentText("Entrez le nom de votre trajet favori:");
        return dialog.showAndWait();
    }

    /**
     * Change the value of the both combobox with the data from the favorite combobox
     *
     * @param origin the origin station of the travel
     * @param destination the destination station of the travel
     */
    public void printFavorite(StationsDto origin, StationsDto destination){
        originComboBox.setValue(origin);
        destinationComboBox.setValue(destination);
    }

    /**
     * Show a confirmation alert with a specified message and return true if the button ok is pressed
     *
     * @param msg the message of the confirmation
     * @return true if the button pressed is "OK"
     */
    public boolean showConfirmationAlert(String msg){
        this.alertError = new Alert(Alert.AlertType.CONFIRMATION,msg, ButtonType.OK, ButtonType.NO);
        this.alertError.showAndWait();
        return alertError.getResult() == ButtonType.OK;
    }

    /**
     * Set 2 button to visible
     */
    public void changeFavorite() {
        deleteFavoriteButton.setVisible(true);
        printFavoriteButton.setVisible(true);
    }

    /**
     * Refresh all combobox of the view
     *
     * @param allStations list of all stations of the project
     * @param allFavorite list of all favorites of the project
     */
    public void refreshAll(List<StationsDto> allStations, List<FavoritesDto> allFavorite) {
        this.originComboBox.getItems().addAll(allStations);
        this.destinationComboBox.getItems().addAll(allStations);
        this.favoriteComboBox.getItems().addAll(allFavorite);
    }

    /**
     * Refresh the combobox of favorites with the data given
     *
     * @param allFavorite list of all favorites of the project
     */
    public void refreshFavorite(List<FavoritesDto> allFavorite){
        favoriteComboBox.getSelectionModel().clearSelection();
        favoriteComboBox.setValue(null);
        favoriteComboBox.getItems().setAll(allFavorite);
    }

    /**
     * Show the alert error to the user with the specified message
     *
     * @param message the specified message of the error
     */
    public void printError(String message) {
        this.alertError = new Alert(Alert.AlertType.ERROR, message, ButtonType.CLOSE);
        this.alertError.showAndWait();
    }


}
