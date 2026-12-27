import FileMetrix.IO.FolderContentReader;
import FileMetrix.UI.ConsoleMenu;

/**
 * Entry point of the program.
 */
public class Main {
    void main() {
        /*ConsoleMenu runner = new ConsoleMenu();
        runner.banner();*/

        FolderContentReader folderContentReader = new FolderContentReader("data/fileTest");
    }
}