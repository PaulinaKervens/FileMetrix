package FileMetrix.Manager;

import java.io.File;

public class FileManager {
    private String filename;
    private File file;

    public FileManager (String filename) {
        this.filename = filename;
        this.file = new File(filename);
    }

    /**
     *
     * @return
     */
   public boolean connectFile() {
        if (file.exists() && file.isFile())
            return true;
        return false;
   }


}
