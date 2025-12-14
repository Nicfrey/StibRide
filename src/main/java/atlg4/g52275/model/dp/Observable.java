package atlg4.g52275.model.dp;

/**
 * Design Pattern Observable
 *
 * @author 52275
 */
public interface Observable {
    /**
     * Method that register the observer in param
     *
     * @param obs an observer we want to add
     */
    void registerObserver(Observer obs);

    /**
     * Method that remove an observer from the list of observer
     *
     * @param obs the observer we want to remove
     */
    void removeObserver(Observer obs);

    /**
     * Methods that notify all of the observers registered and update them
     */
    void notifyObservers();
}
