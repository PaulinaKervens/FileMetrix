import FileMetrix.IO.FolderContentReader;
import FileMetrix.Model.FileMetaData;
import FileMetrix.UI.ConsoleMenu;

import java.io.IOException;
import java.util.List;

/**
 * Entry point of the program.
 */
public class Main {
    void main() throws IOException {
        /*ConsoleMenu runner = new ConsoleMenu();
        runner.banner();*/

        FolderContentReader folderContentReader = new FolderContentReader("src");
        List<FileMetaData> f = folderContentReader.extractFiles();
    }
}