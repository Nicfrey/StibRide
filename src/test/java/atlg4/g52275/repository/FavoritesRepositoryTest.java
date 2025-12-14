package atlg4.g52275.repository;

import atlg4.g52275.db.FavoritesDao;
import atlg4.g52275.exception.RepositoryException;
import atlg4.g52275.model.FavoritesDto;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.junit.platform.runner.JUnitPlatform;
import org.junit.runner.RunWith;
import org.mockito.Mock;
import org.mockito.Mockito;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.ArrayList;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

@ExtendWith(MockitoExtension.class)
@RunWith(JUnitPlatform.class)
class FavoritesRepositoryTest {

    @Mock
    private FavoritesDao mock;

    private static final String NAME_96 = "Favori 96";
    private static final String NAME_42 = "Favori 42";
    private final FavoritesDto fav96;
    private final FavoritesDto fav42;
    private final List<FavoritesDto> all;

    public FavoritesRepositoryTest() {
        all = new ArrayList<>();
        fav96 = new FavoritesDto(0,NAME_96,8022,8282);
        fav42 = new FavoritesDto(1, NAME_42, 8372,8042);
        all.add(fav42);
    }

    @BeforeEach
    void init() throws RepositoryException{
        Mockito.lenient().when(mock.selectAll()).thenReturn(all);
        Mockito.lenient().when(mock.selectWithName(NAME_42)).thenReturn(fav42);
        Mockito.lenient().when(mock.select(1)).thenReturn(fav42);
    }


    @Test
    void addNewFavorite() throws Exception{
        System.out.println("testAddNew");
        FavoritesRepository instance = new FavoritesRepository(mock);
        instance.add(fav96);
        Mockito.verify(mock, Mockito.times(1)).selectWithName(NAME_96);
        Mockito.verify(mock, Mockito.times(1)).insert(fav96);
    }

    @Test
    void addExistingFavorite() throws Exception {
        System.out.println("testAddNew");
        FavoritesRepository instance = new FavoritesRepository(mock);
        FavoritesDto fav = instance.getWithName(NAME_42);
        fav42.setDestination(8322);
        instance.add(fav);
        Mockito.verify(mock, Mockito.times(1)).selectWithName(NAME_42);
        Mockito.verify(mock, Mockito.times(0)).insert(fav42);
        Mockito.verify(mock,Mockito.times(1)).update(fav42);
    }

    @Test
    void getAll() throws Exception {
        System.out.println("testGetAll");
        FavoritesRepository instance = new FavoritesRepository(mock);
        List<FavoritesDto> result = instance.getAll();
        Assertions.assertEquals(result,all);
        Mockito.verify(mock,Mockito.times(1)).selectAll();
    }

    @Test
    void getExist() throws Exception {
        System.out.println("testGetExist");
        FavoritesRepository instance = new FavoritesRepository(mock);
        FavoritesDto result = instance.get(1);
        Assertions.assertEquals(result, fav42);
        Mockito.verify(mock,Mockito.times(1)).select(1);
    }

    @Test
    void containsExist() throws Exception{
        System.out.println("testContainsExist");
        FavoritesRepository instance = new FavoritesRepository(mock);
        boolean result = instance.contains(1);
        Assertions.assertTrue(result);
        Mockito.verify(mock,Mockito.times(1)).select(1);
    }

    @Test
    void containsNotExist() throws Exception{
        System.out.println("testContainsNotExist");
        FavoritesRepository instance = new FavoritesRepository(mock);
        boolean result = instance.contains(3);
        Assertions.assertFalse(result);
        Mockito.verify(mock,Mockito.times(1)).select(3);
    }

    @Test
    void getWithName() throws Exception {
        System.out.println("testGetWithName");
        FavoritesRepository instance = new FavoritesRepository(mock);
        FavoritesDto result = instance.getWithName(NAME_42);
        Assertions.assertEquals(result, fav42);
        Mockito.verify(mock,Mockito.times(1)).selectWithName(NAME_42);
    }

    @Test
    void containsNameExist() throws Exception {
        System.out.println("testContainsNameExist");
        FavoritesRepository instance = new FavoritesRepository(mock);
        boolean result = instance.containsName(NAME_42);
        Assertions.assertTrue(result);
        Mockito.verify(mock,Mockito.times(1)).selectWithName(NAME_42);
    }
    @Test
    void containsNameNotExist() throws Exception {
        System.out.println("testContainsNameNotExist");
        FavoritesRepository instance = new FavoritesRepository(mock);
        boolean result = instance.containsName(NAME_96);
        Assertions.assertFalse(result);
        Mockito.verify(mock,Mockito.times(1)).selectWithName(NAME_96);
    }
}