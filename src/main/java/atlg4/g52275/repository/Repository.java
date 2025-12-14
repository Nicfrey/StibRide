package atlg4.g52275.repository;

import atlg4.g52275.dto.Dto;
import atlg4.g52275.exception.RepositoryException;

import java.util.List;

/**
 * Repository pattern to manage a resource of the application. In this case, a database
 *
 * @author 52275
 * @param <K> key of an element
 * @param <T> an element
 */
public interface Repository<K, T extends Dto<K>> {

    /**
     * Add an element to the repository. If the element exists, the repository updates the element
     *
     * @param item the element to add
     * @throws RepositoryException if the repository can't access to the element
     */
    void add(T item) throws RepositoryException;

    /**
     * Remove the element of the specific key
     *
     * @param key key of the element to remove
     * @throws RepositoryException if the repository can't access to the element
     */
    void remove(K key) throws RepositoryException;

    /**
     * Returns all the elements of the repository
     *
     * @return all the elements of the repository
     *
     * @throws RepositoryException if the repository can't access to the element
     */
    List<T> getAll() throws RepositoryException;

    /**
     * Return the element of the repository with the specific key
     *
     * @param key key of the element to return
     * @return element from the repository with the specific key
     * @throws RepositoryException if the repository can't access to the element
     */
    T get(K key) throws RepositoryException;

    /**
     * Return true if the element exists in the repository with the specific key and false if not.
     *
     * @param key key of the element to return
     * @return true if the element exists in the repository with the specific key and false if not
     * @throws RepositoryException if the repository can't access to the element
     */
    boolean contains(K key) throws RepositoryException;
}
