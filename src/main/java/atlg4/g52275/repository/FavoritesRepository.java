package atlg4.g52275.repository;

import atlg4.g52275.db.FavoritesDao;
import atlg4.g52275.db.StationsDao;
import atlg4.g52275.exception.RepositoryException;
import atlg4.g52275.model.FavoritesDto;

import java.util.List;

/**
 * Repository of the favorites. This repository can Add, remove, update and select every favorite
 *
 * @author 52275
 */
public class FavoritesRepository implements Repository<Integer, FavoritesDto> {

    /**
     * The direct access object of favorite
     */
    private final FavoritesDao dao;

    /**
     * Create a new instance of FavoritesRepository with a compatible FavoritesDao
     */
    public FavoritesRepository(){
        this.dao = FavoritesDao.getInstance();
    }

    /**
     * Create a new instance of FavoriteRepository. The compatible FavoriteDao has to be given
     *
     * @param dao the compatible FavoritesDao
     */
    FavoritesRepository(FavoritesDao dao){
        this.dao = dao;
    }

    @Override
    public void add(FavoritesDto item) throws RepositoryException {
        if(item.getKey() != 0 && (contains(item.getKey())) || containsName(item.getName()) ){
            dao.update(item);
        } else {
            dao.insert(item);
        }
    }

    @Override
    public void remove(Integer key) throws RepositoryException {
        if(contains(key)) {
            dao.delete(key);
        } else {
            throw new RepositoryException("Item not exist");
        }
    }

    @Override
    public List<FavoritesDto> getAll() throws RepositoryException {
        return dao.selectAll();
    }

    @Override
    public FavoritesDto get(Integer key) throws RepositoryException {
        return dao.select(key);
    }

    @Override
    public boolean contains(Integer key) throws RepositoryException {
        FavoritesDto favoritesDto = get(key);
        return favoritesDto != null;
    }

    /**
     * Return the element from the repository with the name specified
     *
     * @param name the name of the favorite
     * @return the element from the repository with the name specified
     * @throws RepositoryException if the repository can't access to the element
     */
    public FavoritesDto getWithName(String name) throws RepositoryException {
        return dao.selectWithName(name);
    }

    /**
     * Return true if the repository has an element with the specified name
     *
     * @param name the name of the favorite
     * @return true if the repository has an element with the specified name
     * @throws RepositoryException if the repository can't access to the element
     */
    public boolean containsName(String name) throws RepositoryException {
        FavoritesDto favoritesDto = getWithName(name);
        return favoritesDto != null;
    }
}
