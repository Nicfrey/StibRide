package atlg4.g52275.model;

import atlg4.g52275.dto.Dto;

import java.util.List;

/**
 * Data transfer object of a stations. The key of the student is an integer, its
 * id.
 *
 * @author 52275
 */
public class StationsDto extends Dto<Integer> {

    /**
     * The name of the station
     */
    private final String name;

    /**
     * Constructor of StationsDto that create a new instance
     * @param key the id of the station
     * @param name the name of the station
     */
    public StationsDto(Integer key, String name) {
        super(key);
        this.name = name;
    }

    /**
     * Return the name of the station
     *
     * @return the name of the station
     */
    public String getName() {
        return name;
    }

    @Override
    public String toString() {
        return name;
    }
}
