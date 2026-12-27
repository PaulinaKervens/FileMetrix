
package FileMetrix.IO;

import FileMetrix.Model.FileMetaData;

import java.io.File;
import java.io.FileNotFoundException;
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

    /** Attribute to store the folder path */
    private final Path rootPath;
    private final FileMetaData metaData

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
        // Convert the Path attribute to string for better manipulation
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
    private void extractFiles() throws IOException {
            // Check if the path is valid
            validatePath();

            Deque<Path> pathsStack = new ArrayDeque<>();
            pathsStack.push(rootPath);

            ArrayList<FileMetaData> fileMetaData = null;

            // Start the traversal in the path
            while (!pathsStack.isEmpty()) {
                // pop the first path
                Path current = pathsStack.pop();

                // check if the current path is a isSymbolicLink
                if (Files.isSymbolicLink(current)) {
                    continue;   // Skip that path
                }

                // Check if it's a RegularFile
                if (Files.isRegularFile(current)) {
                    // Wrap it to catch the exception
                    try {
                        // add the metadata collected in the list
                        fileMetaData.add(new FileContentReader(current).retrieveMetadata());
                    } catch (IOException e) {
                        throw new RuntimeException(e);
                    }
                }
                else if (Files.isDirectory(current)) {
                    try(Stream<Path> entries = Files.list(current)) {
                        // process each entry
                        entries.forEach(
                                entry -> {
                                    pathsStack.push(entry);
                                }
                        );
                    } catch (IOException ioException) {
                        ioException.fillInStackTrace();
                        ioException.getMessage();
                    }
                }
            }

        }

}




/**
 For extractFiles(), I would follow this flow:
 1. Call validatePath() before starting.
 2. Put rootPath onto a stack.

 3. Pop the next path from the stack.
    pop(Files.list(0)

 4. If Files.isDirectory() returns true, read its immediate children and push them onto the stack.
 5. Otherwise, check Files.isRegularFile(). If it returns true, pass that path to FileContentReader and collect its metadata.
 6. Repeat until the stack is empty.
 */
