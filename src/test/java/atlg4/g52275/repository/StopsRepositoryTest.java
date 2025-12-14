package atlg4.g52275.repository;

import atlg4.g52275.db.StopsDao;
import atlg4.g52275.exception.RepositoryException;
import atlg4.g52275.model.StopsDto;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.BeforeAll;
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
class StopsRepositoryTest {

    @Mock
    private StopsDao mock;

    private final List<StopsDto> all;

    public StopsRepositoryTest() {
        all = new ArrayList<>();
        all.add(new StopsDto(0,1,8382,1));
        all.add(new StopsDto(0,1,8742,2));
        all.add(new StopsDto(0,1,8292,3));
        all.add(new StopsDto(0,1,8282,4));
        all.add(new StopsDto(0,1,8272,5));
        all.add(new StopsDto(0,1,8012,6));
        all.add(new StopsDto(0,1,8022,7));
        all.add(new StopsDto(0,1,8032,8));
        all.add(new StopsDto(0,1,8042,9));
        all.add(new StopsDto(0,1,8052,10));
        all.add(new StopsDto(0,1,8062,11));
        all.add(new StopsDto(0,1,8072,12));
        all.add(new StopsDto(0,1,8082,13));
        all.add(new StopsDto(0,1,8092,14));
        all.add(new StopsDto(0,1,8102,15));
        all.add(new StopsDto(0,1,8112,16));
        all.add(new StopsDto(0,1,8122,17));
        all.add(new StopsDto(0,1,8132,18));
        all.add(new StopsDto(0,1,8142,19));
        all.add(new StopsDto(0,1,8152,20));
        all.add(new StopsDto(0,1,8161,21));
        all.add(new StopsDto(0,2,8764,1));
        all.add(new StopsDto(0,2,8754,2));
        all.add(new StopsDto(0,2,8742,3));
        all.add(new StopsDto(0,2,8382,4));
        all.add(new StopsDto(0,2,8372,5));
        all.add(new StopsDto(0,2,8362,6));
        all.add(new StopsDto(0,2,8352,7));
        all.add(new StopsDto(0,2,8342,8));
        all.add(new StopsDto(0,2,8332,9));
        all.add(new StopsDto(0,2,8322,10));
        all.add(new StopsDto(0,2,8312,11));
        all.add(new StopsDto(0,2,8302,12));
        all.add(new StopsDto(0,2,8042,13));
        all.add(new StopsDto(0,2,8412,14));
        all.add(new StopsDto(0,2,8422,15));
        all.add(new StopsDto(0,2,8432,16));
        all.add(new StopsDto(0,2,8442,17));
        all.add(new StopsDto(0,2,8462,18));
        all.add(new StopsDto(0,2,8472,19));
        all.add(new StopsDto(0,5,8641,1));
        all.add(new StopsDto(0,5,8652,2));
        all.add(new StopsDto(0,5,8662,3));
        all.add(new StopsDto(0,5,8672,4));
        all.add(new StopsDto(0,5,8682,5));
        all.add(new StopsDto(0,5,8692,6));
        all.add(new StopsDto(0,5,8702,7));
        all.add(new StopsDto(0,5,8712,8));
        all.add(new StopsDto(0,5,8722,9));
        all.add(new StopsDto(0,5,8382,10));
        all.add(new StopsDto(0,5,8742,11));
        all.add(new StopsDto(0,5,8292,12));
        all.add(new StopsDto(0,5,8282,13));
        all.add(new StopsDto(0,5,8272,14));
        all.add(new StopsDto(0,5,8012,15));
        all.add(new StopsDto(0,5,8022,16));
        all.add(new StopsDto(0,5,8032,17));
        all.add(new StopsDto(0,5,8042,18));
        all.add(new StopsDto(0,5,8052,19));
        all.add(new StopsDto(0,5,8062,20));
        all.add(new StopsDto(0,5,8072,21));
        all.add(new StopsDto(0,5,8202,22));
        all.add(new StopsDto(0,5,8212,23));
        all.add(new StopsDto(0,5,8222,24));
        all.add(new StopsDto(0,5,8232,25));
        all.add(new StopsDto(0,5,8242,26));
        all.add(new StopsDto(0,5,8252,27));
        all.add(new StopsDto(0,5,8262,28));
        all.add(new StopsDto(0,6,8833,1));
        all.add(new StopsDto(0,6,8824,2));
        all.add(new StopsDto(0,6,8814,3));
        all.add(new StopsDto(0,6,8804,4));
        all.add(new StopsDto(0,6,8794,5));
        all.add(new StopsDto(0,6,8784,6));
        all.add(new StopsDto(0,6,8774,7));
        all.add(new StopsDto(0,6,8764,8));
        all.add(new StopsDto(0,6,8754,9));
        all.add(new StopsDto(0,6,8742,10));
        all.add(new StopsDto(0,6,8382,11));
        all.add(new StopsDto(0,6,8372,12));
        all.add(new StopsDto(0,6,8362,13));
        all.add(new StopsDto(0,6,8352,14));
        all.add(new StopsDto(0,6,8342,15));
        all.add(new StopsDto(0,6,8332,16));
        all.add(new StopsDto(0,6,8322,17));
        all.add(new StopsDto(0,6,8312,18));
        all.add(new StopsDto(0,6,8302,19));
        all.add(new StopsDto(0,6,8042,20));
        all.add(new StopsDto(0,6,8412,21));
        all.add(new StopsDto(0,6,8422,22));
        all.add(new StopsDto(0,6,8432,23));
        all.add(new StopsDto(0,6,8442,24));
        all.add(new StopsDto(0,6,8462,25));
        all.add(new StopsDto(0,6,8472,26));
    }

    @BeforeEach
    void init() throws RepositoryException {
        Mockito.lenient().when(mock.selectAll()).thenReturn(all);
    }

    @Test
    void getAll() throws Exception{
        System.out.println("testGetAll");
        StopsRepository instance = new StopsRepository(mock);
        List<StopsDto> result = instance.getAll();
        Assertions.assertEquals(result,all);
        Mockito.verify(mock,Mockito.times(1)).selectAll();
    }

}