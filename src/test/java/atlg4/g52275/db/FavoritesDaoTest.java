package atlg4.g52275.db;

import atlg4.g52275.model.FavoritesDto;
import org.junit.Test;

import java.net.URI;
import java.net.URISyntaxException;
import java.nio.file.Paths;
import java.util.ArrayList;
import java.util.List;

import static org.junit.Assert.*;

public class FavoritesDaoTest {

    private final static String FILE_URL = "data/sqlite/data.db";
    private String url;
    private final List<FavoritesDto> all;

    private final FavoritesDto favorite1;

    public FavoritesDaoTest(){
        all = new ArrayList<>();
        all.add(new FavoritesDto(1,"Favori 1",8042,8372));
        all.add(new FavoritesDto(2,"Favori 2",8764,8382));
        all.add(new FavoritesDto(3,"Favori 3",8292,8302));
        all.add(new FavoritesDto(4,"Favori 4",8122,8754));
        favorite1 = new FavoritesDto(2,"Favori 2",8764,8382);
        try {
            URI uri = ClassLoader.getSystemResource(FILE_URL).toURI();
            url = Paths.get(uri).toString();
        } catch (URISyntaxException e) {
            e.printStackTrace();
        }
    }

    @Test
    public void selectAll() throws Exception{
        System.out.println("testSelectAll");
        FavoritesDao instance = new FavoritesDao(url);
        List<FavoritesDto> result = instance.selectAll();
        assertEquals(result,all);
    }

    @Test
    public void select() throws Exception{
        System.out.println("testSelect");
        FavoritesDao instance = new FavoritesDao(url);
        FavoritesDto result = instance.select(2);
        assertEquals(favorite1,result);
    }

    @Test
    public void selectWithName() throws Exception{
        System.out.println("testSelectWithName");
        FavoritesDao instance = new FavoritesDao(url);
        FavoritesDto result = instance.selectWithName("Favori 2");
        assertEquals(favorite1,result);
    }

}