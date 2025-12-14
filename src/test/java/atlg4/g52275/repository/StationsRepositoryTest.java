package atlg4.g52275.repository;

import atlg4.g52275.db.StationsDao;
import atlg4.g52275.exception.RepositoryException;
import atlg4.g52275.model.StationsDto;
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

@ExtendWith(MockitoExtension.class)
@RunWith(JUnitPlatform.class)
public class StationsRepositoryTest {

    @Mock
    private StationsDao mock;

    private final StationsDto gc;
    private final List<StationsDto> all;

    private static final int KEY = 8022;

    public StationsRepositoryTest() {
        gc = new StationsDto(KEY,"GARE CENTRALE");

        all = new ArrayList<>();
        all.add(new StationsDto(8012,"DE BROUCKERE"));
        all.add(new StationsDto(8022,"GARE CENTRALE"));
        all.add(new StationsDto(8032,"PARC"));
        all.add(new StationsDto(8042,"ARTS-LOI"));
        all.add(new StationsDto(8052,"MAELBEEK"));
        all.add(new StationsDto(8062,"SCHUMAN"));
        all.add(new StationsDto(8072,"MERODE"));
        all.add(new StationsDto(8082,"MONTGOMERY"));
        all.add(new StationsDto(8092,"JOSEPH.-CHARLOTTE"));
        all.add(new StationsDto(8102,"GRIBAUMONT"));
        all.add(new StationsDto(8112,"TOMBERG"));
        all.add(new StationsDto(8122,"ROODEBEEK"));
        all.add(new StationsDto(8132,"VANDERVELDE"));
        all.add(new StationsDto(8142,"ALMA"));
        all.add(new StationsDto(8152,"CRAINHEM"));
        all.add(new StationsDto(8161,"STOCKEL"));
        all.add(new StationsDto(8202,"THIEFFRY"));
        all.add(new StationsDto(8212,"PETILLON"));
        all.add(new StationsDto(8222,"HANKAR"));
        all.add(new StationsDto(8232,"DELTA"));
        all.add(new StationsDto(8242,"BEAULIEU"));
        all.add(new StationsDto(8252,"DEMEY"));
        all.add(new StationsDto(8262,"HERRMANN-DEBROUX"));
        all.add(new StationsDto(8272,"SAINTE-CATHERINE"));
        all.add(new StationsDto(8282,"COMTE DE FLANDRE"));
        all.add(new StationsDto(8292,"ETANGS NOIRS"));
        all.add(new StationsDto(8302,"TRONE"));
        all.add(new StationsDto(8312,"PORTE DE NAMUR"));
        all.add(new StationsDto(8322,"LOUISE"));
        all.add(new StationsDto(8332,"HOTEL DES MONNAIES"));
        all.add(new StationsDto(8342,"PORTE DE HAL"));
        all.add(new StationsDto(8352,"GARE DU MIDI"));
        all.add(new StationsDto(8362,"CLEMENCEAU"));
        all.add(new StationsDto(8372,"DELACROIX"));
        all.add(new StationsDto(8382,"GARE DE L'OUEST"));
        all.add(new StationsDto(8412,"MADOU"));
        all.add(new StationsDto(8422,"BOTANIQUE"));
        all.add(new StationsDto(8432,"ROGIER"));
        all.add(new StationsDto(8442,"YSER"));
        all.add(new StationsDto(8462,"RIBAUCOURT"));
        all.add(new StationsDto(8472,"ELISABETH"));
        all.add(new StationsDto(8641,"ERASME"));
        all.add(new StationsDto(8652,"EDDY MERCKX"));
        all.add(new StationsDto(8662,"CERIA"));
        all.add(new StationsDto(8672,"LA ROUE"));
        all.add(new StationsDto(8682,"BIZET"));
        all.add(new StationsDto(8692,"VEEWEYDE"));
        all.add(new StationsDto(8702,"SAINT-GUIDON"));
        all.add(new StationsDto(8712,"AUMALE"));
        all.add(new StationsDto(8722,"JACQUES BREL"));
        all.add(new StationsDto(8742,"BEEKKANT"));
        all.add(new StationsDto(8754,"OSSEGHEM"));
        all.add(new StationsDto(8764,"SIMONIS"));
        all.add(new StationsDto(8774,"BELGICA"));
        all.add(new StationsDto(8784,"PANNENHUIS"));
        all.add(new StationsDto(8794,"BOCKSTAEL"));
        all.add(new StationsDto(8804,"STUYVENBERGH"));
        all.add(new StationsDto(8814,"HOUBA-BRUGMANN"));
        all.add(new StationsDto(8824,"HEYSEL"));
        all.add(new StationsDto(8833,"ROI BAUDOUIN"));
    }

    @BeforeEach
    void init() throws RepositoryException {
        System.out.println("==== BEFORE EACH ====");
        Mockito.lenient().when(mock.select(gc.getKey())).thenReturn(gc);
        Mockito.lenient().when(mock.selectAll()).thenReturn(all);
    }

    @Test
    public void getAll() throws Exception{
        System.out.println("testGetAll");
        StationsRepository instance = new StationsRepository(mock);
        List<StationsDto> result = instance.getAll();
        Assertions.assertEquals(result, all);
        Mockito.verify(mock,Mockito.times(1)).selectAll();
    }

    @Test
    public void getExist() throws Exception{
        System.out.println("testGetExist");
        StationsRepository instance = new StationsRepository(mock);
        StationsDto result = instance.get(KEY);
        Assertions.assertEquals(gc,result);
        Mockito.verify(mock,Mockito.times(1)).select(KEY);
    }

    @Test
    public void contains() throws Exception{
        System.out.println("testContains");
        StationsRepository instance = new StationsRepository(mock);
        boolean result = instance.contains(KEY);
        Assertions.assertTrue(result);
        Mockito.verify(mock, Mockito.times(1)).select(KEY);
    }

}