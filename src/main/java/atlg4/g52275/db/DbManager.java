package atlg4.g52275.db;

import atlg4.g52275.config.ConfigManager;

import java.io.File;
import java.nio.file.Path;

/**
 * Link the repository to the file managed by the application (database)
 *
 * @author 52275
 */
public class DbManager {

    /**
     * url of the file (database)
     */
    private final String url;

    /**
     * Create a new instance of DbManage with the url of the file (database)
     */
    private DbManager(){
        url = ConfigManager.getInstance().getProperties("file.url");
    }

    /**
     * Return the instance of the DbManager
     *
     * @return the instance of the DbManager
     */
    static DbManager getInstance() {
        return DbManagerHolder.INSTANCE;
    }

    /**
     * Return the file with the attribute url of the class
     *
     * @return the file with the attribute url of the class
     */
    private File getFile(){
        return new File(url);
    }

    /**
     * Return the path of the file
     *
     * @return the path of the file
     */
    Path path(){
        return getFile().toPath();
    }

    private static class DbManagerHolder{

        private static final DbManager INSTANCE = new DbManager();
    }
}
