
package FileMetrix.IO;

import FileMetrix.Model.FileMetaData;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.InvalidPathException;
import java.nio.file.NoSuchFileException;
import java.nio.file.NotDirectoryException;
import java.nio.file.Path;
import java.util.*;
import java.util.stream.Stream;

/**
 * Class FolderContentReader, which takes a root folder and retrieves
 * every file inside it using Depth-First Search (DFS).
 */
public class FolderContentReader {

    /**
     * Attribute to store the folder path
     */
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
     * @throws IOException           if the path cannot be accessed.
     * @throws NoSuchFileException   if the path does not exist.
     * @throws NotDirectoryException if the path is not a directory.
     */
    private void validatePath() throws IOException {
        // Convert the Path attribute to string for better manipulation
        String pathString = rootPath.toString();

        // Check if the filepath exist
        if (!Files.exists(rootPath)) {
            throw new NoSuchFileException(pathString);
        }

        // Check if the filepath is a directory
        if (!Files.isDirectory(rootPath)) {
            throw new NotDirectoryException(pathString);
        }

    }

    /**
     * Method that traverse the folder by using a Depth-First Search (DFS) to
     * identifies files and subdirectories, then sends all individual files to
     * FileContentReader to collects the resulting metadata.
     */
    private List<FileMetaData> extractFiles() throws IOException {
        // Check if the path is valid
        validatePath();

        Deque<Path> pathsStack = new ArrayDeque<>();
        pathsStack.push(rootPath);

        // Store the metadata collected from regular files
        List<FileMetaData> fileMetaData = new ArrayList<>();

        // Start the traversal
        while (!pathsStack.isEmpty()) {
            // Pop the next path
            Path current = pathsStack.pop();

            // Skip symbolic links
            if (Files.isSymbolicLink(current)) {
                continue;
            }

            // Check if it's a regular file
            if (Files.isRegularFile(current)) {
                fileMetaData.add(new FileContentReader(current).retrieveMetadata());
            }
            // Check if it's a directory
            else if (Files.isDirectory(current)) {
                // List and process the directory's immediate entries
                try (Stream<Path> entries = Files.list(current)) {
                    entries.forEach(pathsStack::push);
                }
            }
        }

        return fileMetaData;
    }

}