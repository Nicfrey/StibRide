package atlg4.g52275.dto;

import java.util.Objects;

/**
 * Generic class to build a Data Transfer Object. The data carried is known by his key
 *
 * @author 52275
 * @param <K> key of the data
 */
public class Dto<K> {

    /**
     * key of the data
     */
    protected K key;

    /**
     * Create a new instance of Dto with the key of the data
     *
     * @param key key of the data
     */
    protected Dto(K key){
        if(key == null){
            throw new IllegalArgumentException("Key is missing " + key);
        }
        this.key = key;
    }

    /**
     * Return the key of the data
     *
     * @return the key of the data
     */
    public K getKey() {
        return key;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Dto<?> dto = (Dto<?>) o;
        return Objects.equals(key, dto.key);
    }

    @Override
    public int hashCode() {
        return Objects.hash(key);
    }
}
