package atlg4.g52275.db;

import atlg4.g52275.exception.RepositoryException;
import atlg4.g52275.model.StationsDto;
import atlg4.g52275.repository.Dao;

import java.nio.file.Path;
import java.nio.file.Paths;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

/**
 * Data access object for an object in database of Stations
 *
 * @author 52275
 */
public class StationsDao implements Dao<Integer, StationsDto> {

    /**
     * The path of the file
     */
    private final Path path;

    /**
     * Create a new instance of StationsDao with the path of the file
     */
    private StationsDao(){
        this.path = DbManager.getInstance().path();
    }

    /**
     * Create a new instance of StationsDao. The path of the file has to be given with his uri
     *
     * @param uri link of the file
     */
    public StationsDao(String uri) {
        this.path = Paths.get(uri);
    }

    /**
     * Return the instance of StationsDao
     *
     * @return the instance of StationsDao
     */
    public static StationsDao getInstance(){
        return StationsDaoHolder.INSTANCE;
    }

    @Override
    public void insert(StationsDto item){
        // Not Used
    }

    @Override
    public void delete(Integer key){
        // Not Used
    }

    @Override
    public void update(StationsDto item) {
        // Not Used
    }

    @Override
    public List<StationsDto> selectAll() throws RepositoryException {
        List<StationsDto> resultList = new ArrayList<>();
        try {
            Connection connection = DriverManager.getConnection("jdbc:sqlite:"+path);
            Statement stmt = connection.createStatement();

            String query = "SELECT id, name FROM STATIONS";
            ResultSet result = stmt.executeQuery(query);

            while(result.next()){
                int id = result.getInt("id");
                String name = result.getString("name");
                resultList.add(new StationsDto(id,name));
            }
        } catch (SQLException e) {
            throw new RepositoryException(e);
        }
        return resultList;
    }

    @Override
    public StationsDto select(Integer key) throws RepositoryException {
        StationsDto resultDto = null;
        try {
            Connection connection = DriverManager.getConnection("jdbc:sqlite:"+path);
            Statement stmt = connection.createStatement();

            String query = "SELECT id, name FROM STATIONS WHERE id =" + key;
            ResultSet result = stmt.executeQuery(query);

            while(result.next()){
                int id = result.getInt("id");
                String name = result.getString("name");
                resultDto = new StationsDto(id,name);
            }
        } catch (SQLException e) {
            throw new RepositoryException(e);
        }
        return resultDto;
    }

    private static class StationsDaoHolder {
        private static final StationsDao INSTANCE = new StationsDao();
    }
}
