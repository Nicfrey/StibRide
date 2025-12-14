package atlg4.g52275.model;

import atlg4.g52275.dto.Dto;

/**
 * Data transfer object of a stops. The key of the student is an integer, its
 * id. (The id is not considered in this class)
 *
 * @author 52275
 */
public class StopsDto extends Dto<Integer> {

    /**
     * The order on the metro line
     */
    private final int idOrder;
    /**
     * the id of the station where the stop is
     */
    private final int idStation;
    /**
     * The id of the line of metro that came to the stops
     */
    private final int idLine;
    /**
     * Constructor of StopsDto that create a new instance
     *
     * @param key the id of the stops (not considered)
     * @param idLine The id of the line of metro that came to the stops
     * @param idStation the id of the station where the stop is
     * @param idOrder The order on the metro line
     */
    public StopsDto(Integer key, int idLine, int idStation, int idOrder) {
        super(key);
        this.idOrder = idOrder;
        this.idStation = idStation;
        this.idLine = idLine;
    }

    /**
     * Return the id of the station where the stop is
     * @return the id of the station where the stop is
     */
    public int getIdStation() {
        return idStation;
    }

    /**
     * Return The id of the line of metro that came to the stops
     *
     * @return The id of the line of metro that came to the stops
     */
    public int getIdLine() {
        return idLine;
    }

    /**
     * Return The order on the metro line
     *
     * @return The order on the metro line
     */
    public int getIdOrder() {
        return idOrder;
    }
}
