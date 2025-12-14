package atlg4.g52275.db;

import atlg4.g52275.exception.RepositoryException;
import atlg4.g52275.model.FavoritesDto;
import atlg4.g52275.repository.Dao;

import java.nio.file.Path;
import java.nio.file.Paths;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

/**
 * Data access object for an object in database of Favorites.
 *
 * @author 52275
 */
public class FavoritesDao implements Dao<Integer, FavoritesDto> {

    /**
     * The path of the file
     */
    private final Path path;

    /**
     * Create a new instance of FavoritesDao with the path of the file.
     */
    private FavoritesDao(){
        this.path = DbManager.getInstance().path();
    }

    /**
     * Create a new instance of FavoritesDao. The path of the file has to be given with his uri
     *
     * @param uri link of the file
     */
    public FavoritesDao(String uri){
        this.path = Paths.get(uri);
    }

    /**
     * Return the instance of FavoritesDao
     *
     * @return the instance of FavoritesDao
     */
    public static FavoritesDao getInstance(){
        return FavoriteDaoHandler.INSTANCE;
    }

    @Override
    public void insert(FavoritesDto item) throws RepositoryException {
        try{
            System.out.println("INSERT FAVORITE");
            Connection connection = DriverManager.getConnection("jdbc:sqlite:"+path);
            Statement stmt = connection.createStatement();

            String query = "INSERT INTO FAVORITES(name,origin,destination) values('"+ item.getName() +"',"+ item.getOrigin() +
                    "," + item.getDestination() + ")";
            stmt.executeUpdate(query);
        } catch (SQLException e){
            throw  new RepositoryException(e);
        }
    }

    @Override
    public void delete(Integer key) throws RepositoryException {
        try {
            System.out.println("DELETE FAVORITE");
            Connection connection = DriverManager.getConnection("jdbc:sqlite:"+path);
            Statement stmt = connection.createStatement();
            System.out.println("KEY : " + key);
            String query = "DELETE FROM FAVORITES WHERE id = "+key;
            stmt.executeUpdate(query);
        } catch (SQLException e) {
            throw new RepositoryException(e);
        }
    }

    @Override
    public void update(FavoritesDto item) throws RepositoryException {
        try {
            System.out.println("UPDATE FAVORITE");
            Connection connection = DriverManager.getConnection("jdbc:sqlite:"+path);
            Statement stmt = connection.createStatement();
            System.out.println(item.getKey() + " - " + item + " - " + item.getDestination() + " - " + item.getOrigin());

            String query = "UPDATE FAVORITES SET origin="+item.getOrigin()+",destination="+item.getDestination() + " WHERE id="
                    + item.getKey();
            stmt.executeUpdate(query);
        } catch (SQLException e){
            throw new RepositoryException(e);
        }
    }

    @Override
    public List<FavoritesDto> selectAll() throws RepositoryException {
        List<FavoritesDto> listDto = new ArrayList<>();
        try{
            System.out.println("SELECT ALL FAVORITE");
            Connection connection = DriverManager.getConnection("jdbc:sqlite:"+path);
            Statement stmt = connection.createStatement();

            String query = "SELECT id, name, origin, destination FROM FAVORITES";
            ResultSet result = stmt.executeQuery(query);

            while(result.next()){
                int id = result.getInt("id");
                String name = result.getString("name");
                int origin = result.getInt("origin");
                int destination = result.getInt("destination");
                listDto.add(new FavoritesDto(id,name,origin,destination));
            }
        } catch (SQLException e){
            throw  new RepositoryException(e);
        }
        return listDto;
    }

    @Override
    public FavoritesDto select(Integer key) throws RepositoryException {
        FavoritesDto favoritesDto = null;
        try{
            System.out.println("SELECT FAVORITE");
            Connection connection = DriverManager.getConnection("jdbc:sqlite:"+path);
            Statement stmt = connection.createStatement();

            String query = "SELECT id, name, origin, destination FROM FAVORITES WHERE id=" + key;
            ResultSet result = stmt.executeQuery(query);

            while(result.next()){
                int id = result.getInt("id");
                String name = result.getString("name");
                int origin = result.getInt("origin");
                int destination = result.getInt("destination");
                favoritesDto = new FavoritesDto(id,name,origin,destination);
                System.out.println(favoritesDto.getKey() + " - " + favoritesDto + " - " + favoritesDto.getDestination() + " - " + favoritesDto.getOrigin());
            }
        } catch (SQLException e){
            throw  new RepositoryException(e);
        }
        return favoritesDto;
    }

    /**
     * Return the item from the resource with the specified name (name is unique in the database)
     *
     * @param name the name of the favorite
     * @return the element from the resource with the name
     *
     * @throws RepositoryException if the access of the resource is denied
     */
    public FavoritesDto selectWithName(String name) throws RepositoryException {
        FavoritesDto favoritesDto = null;
        try{
            System.out.println("SELECT WITH NAME FAVORITE");
            Connection connection = DriverManager.getConnection("jdbc:sqlite:"+path);
            Statement stmt = connection.createStatement();

            String query = "SELECT id, name, origin, destination FROM FAVORITES WHERE name='" + name+"'";
            ResultSet result = stmt.executeQuery(query);

            while(result.next()){
                int id = result.getInt("id");
                String resultString = result.getString("name");
                int origin = result.getInt("origin");
                int destination = result.getInt("destination");
                favoritesDto = new FavoritesDto(id,resultString,origin,destination);
                System.out.println(favoritesDto.getKey() + " - " + favoritesDto + " - " + favoritesDto.getDestination() + " - " + favoritesDto.getOrigin());
            }
        } catch (SQLException e){
            throw  new RepositoryException(e);
        }
        return favoritesDto;
    }

    private static class FavoriteDaoHandler {
        private static final FavoritesDao INSTANCE = new FavoritesDao();
    }
}
