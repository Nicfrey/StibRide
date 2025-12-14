package atlg4.g52275.repository;

import atlg4.g52275.db.StationsDao;
import atlg4.g52275.exception.RepositoryException;
import atlg4.g52275.model.StationsDto;

import java.util.List;

/**
 * Repository of the stations. This repository can select any favorite
 */
public class StationsRepository implements Repository<Integer, StationsDto> {

    /**
     * The direct access object of station
     */
    private final StationsDao dao;

    /**
     * Create a new instance of StationsRepository with a compatible StationsDao
     */
    public StationsRepository() {
        this.dao = StationsDao.getInstance();
    }

    /**
     * Create a new instance of StationsRepository. The compatible StationsDao has to be given
     *
     * @param dao the compatible StationsDao
     */
    StationsRepository(StationsDao dao){
        this.dao = dao;
    }

    @Override
    public void add(StationsDto item) {
        dao.insert(item);
    }

    @Override
    public void remove(Integer key) {
        dao.delete(key);
    }

    @Override
    public List<StationsDto> getAll() throws RepositoryException {
        return dao.selectAll();
    }

    @Override
    public StationsDto get(Integer key) throws RepositoryException {
        return dao.select(key);
    }

    @Override
    public boolean contains(Integer key) throws RepositoryException {
        StationsDto result = dao.select(key);
        return result != null;
    }
}
