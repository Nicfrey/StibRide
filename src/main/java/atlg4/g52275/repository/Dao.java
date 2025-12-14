package atlg4.g52275.repository;

import atlg4.g52275.dto.Dto;
import atlg4.g52275.exception.RepositoryException;

import java.util.List;

/**
 * Data access object of a resource (in this project, it's a database)
 *
 * @author 52275
 * @param <K> key of an item
 * @param <T> item of the resource
 */
public interface Dao<K, T extends Dto<K>> {
    /**
     * Insert an element into the resource
     *
     * @param item item to insert
     * @throws RepositoryException if the access of the resource is denied
     */
    void insert(T item) throws RepositoryException;

    /**
     * Delete an element with the specific key from the resource
     *
     * @param key key of the element to delete
     * @throws RepositoryException if the access of the resource is denied
     */
    void delete(K key) throws RepositoryException;

    /**
     * Update an element of the resource. The search is based on the key of the element
     *
     * @param item item to update
     * @throws RepositoryException if the access of the resource is denied
     */
    void update(T item) throws RepositoryException;

    /**
     * Return all items from the resource
     *
     * @return list of elements from the resource
     * @throws RepositoryException if the access of the resource is denied
     */
    List<T> selectAll() throws RepositoryException;

    /**
     * Return the item from the resource with the specified key
     *
     * @param key key of the element to select
     * @return the element from the resource with the key
     * @throws RepositoryException if the access of the resource is denied
     */
    T select(K key) throws RepositoryException;
}
