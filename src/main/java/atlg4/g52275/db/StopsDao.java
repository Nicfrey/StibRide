package atlg4.g52275.db;

import atlg4.g52275.exception.RepositoryException;
import atlg4.g52275.model.StopsDto;
import atlg4.g52275.repository.Dao;

import java.nio.file.Path;
import java.nio.file.Paths;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

/**
 * Data access object for an object in database of Stops
 *
 * @author 52275
 */
public class StopsDao implements Dao<Integer, StopsDto> {

    /**
     * The path of the file
     */
    private final Path path;

    /**
     * Create a new instance of StopsDao with the path of the file
     */
    private StopsDao(){
        this.path = DbManager.getInstance().path();
    }

    /**
     * Create a new instance of StopsDao. The path of the file has to be given with his uri
     *
     * @param uri link of the file
     */
    public StopsDao(String uri){
        this.path = Paths.get(uri);
    }

    /**
     * Return the instance of StopsDao
     *
     * @return the instance of StopsDao
     */
    public static StopsDao getInstance(){
        return StopsDaoHandler.INSTANCE;
    }

    @Override
    public void insert(StopsDto item) {
        // Not used
    }

    @Override
    public void delete(Integer key){
        // Not used
    }

    @Override
    public void update(StopsDto item)  {
        // Not used
    }

    @Override
    public List<StopsDto> selectAll() throws RepositoryException {
        List<StopsDto> listDto = new ArrayList<>();
        System.out.println("SELECT ALL STOPS");
        try {
            Connection connection = DriverManager.getConnection("jdbc:sqlite:"+path);
            Statement stmt = connection.createStatement();

            String query = "SELECT id_line, id_station, id_order FROM STOPS";
            ResultSet resultSet = stmt.executeQuery(query);

            while (resultSet.next()){
                int idLine = resultSet.getInt("id_line");
                int idStation = resultSet.getInt("id_station");
                int idOrder = resultSet.getInt("id_order");
                listDto.add(new StopsDto(0, idLine,idStation,idOrder));
            }
        } catch (SQLException e) {
            throw new RepositoryException(e);
        }
        return listDto;
    }

    @Override
    public StopsDto select(Integer key) {
        // Impossible to return something because the object on database has 2 id
        return null;
    }

    private static class StopsDaoHandler{
        private static final StopsDao INSTANCE = new StopsDao();
    }
}
