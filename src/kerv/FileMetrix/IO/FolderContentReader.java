
package FileMetrix.IO;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.InvalidPathException;
import java.nio.file.NoSuchFileException;
import java.nio.file.NotDirectoryException;
import java.nio.file.Path;
import java.util.Objects;

/**
 * Class FolderContentReader, which takes a root folder and retrieves
 * every file inside it using Depth-First Search (DFS).
 */
public class FolderContentReader {

    /** Attribute to store the folder path */
    private final Path rootPath;

    /**
     * Parameterized constructor with the folder path as argument.
     *
     * @param path the folder path as argument.
     * @throws NullPointerException if the path is null.
     * @throws InvalidPathException if the path syntax is invalid.
     */
    public FolderContentReader(String path) {
        Objects.requireNonNull(path, "Path can't be null");
        this.rootPath = Path.of(path);
    }

    /**
     * Validates that the path exists and represents a directory.
     *
     * @throws IOException if the path cannot be accessed.
     * @throws NoSuchFileException if the path does not exist.
     * @throws NotDirectoryException if the path is not a directory.
     */
    private void validatePath() throws IOException {

        String pathString = rootPath.toString();

        if (!Files.exists(rootPath)) {
            throw new NoSuchFileException(pathString);
        }

        if (!Files.isDirectory(rootPath)) {
            throw new NotDirectoryException(pathString);
        }

    }

    /**
     * Method that traverse the folder by using a Depth-First Search (DFS) to
     * identifies files and subdirectories, then sends all individual files to
     * FileContentReader to collects the resulting metadata.
     */
    private void extractFiles() {
        // Check it the folder exists

    }

}



