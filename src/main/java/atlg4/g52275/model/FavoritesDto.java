package atlg4.g52275.model;

import atlg4.g52275.dto.Dto;

/**
 * Data transfer object of a favorite. The key of the student is an integer, its
 * id.
 *
 * @author 52275
 */
public class FavoritesDto extends Dto<Integer> {

    /**
     * The name of the favorite
     */
    private final String name;
    /**
     * The id of the station to start
     */
    private int idOrigin;
    /**
     * The id of the station to end
     */
    private int idDestination;

    /**
     * Constructor of FavoritesDto that create a new instance
     *
     * @param key the id of the favorite
     * @param name the name of the favorite (unique)
     * @param origin the id of the station to start
     * @param destination the id of the station to end
     */
    public FavoritesDto(Integer key, String name, int origin, int destination) {
        super(key);
        this.name = name;
        this.idOrigin = origin;
        this.idDestination = destination;
    }

    /**
     * Return the name of the favorite
     *
     * @return the name of the favorite
     */
    public String getName() {
        return name;
    }

    /**
     * Return the id of the station to start
     *
     * @return the if of the station to start
     */
    public int getOrigin() {
        return idOrigin;
    }

    /**
     * Return the id of the station to end
     *
     * @return the id of the station to end
     */
    public int getDestination() {
        return idDestination;
    }

    /**
     * Sets of the id of the station to start
     *
     * @param origin the id of the station to start
     */
    public void setOrigin(int origin) {
        this.idOrigin = origin;
    }

    /**
     * Sets of the id of the station to end
     *
     * @param destination the id of the station to end
     */
    public void setDestination(int destination) {
        this.idDestination = destination;
    }

    @Override
    public String toString() {
        return name;
    }
}
