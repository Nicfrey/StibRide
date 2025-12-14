package atlg4.g52275.repository;

import atlg4.g52275.db.StopsDao;
import atlg4.g52275.exception.RepositoryException;
import atlg4.g52275.model.StopsDto;

import java.util.List;

/**
 * Repository of the stops. This repository can select any stops
 *
 * @author 52275
 */
public class StopsRepository implements Repository<Integer, StopsDto >{

    /**
     * The direct access object of stops
     */
    private final StopsDao dao;

    /**
     * Create a new instance of StopsRepository with a compatible StopsDao
     */
    public StopsRepository(){
        this.dao = StopsDao.getInstance();
    }

    /**
     * Create a new instance of StopsRepository. The compatible StopsDao has to be given
     *
     * @param dao
     */
    StopsRepository(StopsDao dao){
        this.dao = dao;
    }

    @Override
    public void add(StopsDto item) {
        dao.insert(item);
    }

    @Override
    public void remove(Integer key) {
        dao.delete(key);
    }

    @Override
    public List<StopsDto> getAll() throws RepositoryException {
        return dao.selectAll();
    }

    @Override
    public StopsDto get(Integer key){
        // Not used
        return null;
    }

    @Override
    public boolean contains(Integer key) {
        // Not used
        return false;
    }
}
