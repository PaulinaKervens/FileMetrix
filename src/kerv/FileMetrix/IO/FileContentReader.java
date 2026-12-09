
package FileMetrix.IO;

import FileMetrix.Model.FileMetaData;

import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.InputStream;
import java.nio.file.Files;
import java.nio.file.Path;

/**
 * Handles reading and inspecting file metadata from a given path.
 */
public class FileContentReader {

    /** Stores the path to the target file. */
    private final Path filePath;

    /**
     * Constructs a FileContentReader and validates that the target
     * path points to an existing, readable regular file.
     *
     * @param filePath the path to the file to inspect
     * @throws IllegalArgumentException if filePath is null
     * @throws FileNotFoundException if the path does not point to a readable regular file
     */
    public FileContentReader(Path filePath) throws FileNotFoundException {
        if (filePath == null) {
            throw new IllegalArgumentException("File path cannot be null.");
        }

        this.filePath = filePath;

        if (!isValidFilePath()) {
            throw new FileNotFoundException("The specified path does not point to a readable regular file: " + filePath);
        }
    }

    /**
     * Collects and returns metadata for the target file, including
     * its name, path, extension, size, last-modified timestamp,
     * and detected format category.
     *
     * @return a FileMetaData instance containing the file information
     * @throws IOException if an I/O error occurs while inspecting the file
     */
    public FileMetaData retrieveMetadata() throws IOException {
        String filename = filePath.getFileName().toString();

        String path = filePath.toString();

        String fileExtension = getFileExtension(filename);

        long fileSizeBytes = getFileSize();

        long lastModified = Files.getLastModifiedTime(filePath).toMillis();

        byte[] fileSignature = retrieveFileSignature();

        FileFormatIdentificator formatIdentification = new FileFormatIdentificator(fileExtension, fileSignature);

        String fileType = String.valueOf(
                formatIdentification.getFormatCategory()
        );

        return new FileMetaData(
                filename,
                path,
                fileExtension,
                fileSizeBytes,
                lastModified,
                fileType
        );
    }

    /**
     * Extracts the file extension without the leading dot.
     *
     * @param filename the name of the file to inspect
     * @return the extension, or an empty string if no extension exists
     * @throws IllegalArgumentException if filename is null or blank
     */
    private String getFileExtension(String filename) {
        if (filename == null || filename.trim().isEmpty()) {
            throw new IllegalArgumentException("Filename cannot be null or empty.");
        }

        int dotIndex = filename.lastIndexOf('.');

        // Ignore hidden files, files without extensions, and trailing dots.
        if (dotIndex <= 0 || dotIndex == filename.length() - 1)
            return "";

        return filename.substring(dotIndex + 1);
    }

    /**
     * Reads the first 16 bytes of the target file to obtain
     * its file signature.
     *
     * @return an array containing the file signature bytes
     * @throws IOException if an I/O error occurs while reading the file
     */
    private byte[] retrieveFileSignature() throws IOException {
        try (InputStream inputStream = Files.newInputStream(filePath)) {
            return inputStream.readNBytes(16);
        }
    }

    /**
     * Checks whether the target path points to an existing,
     * readable regular file.
     *
     * @return true if the path points to a readable regular file; false otherwise
     */
    public boolean isValidFilePath() {
        return Files.isRegularFile(filePath) && Files.isReadable(filePath);
    }

    /**
     * Returns the configured file path.
     *
     * @return the Path associated with this reader
     */
    public Path getFilePath() {
        return filePath;
    }

    /**
     * Retrieves the size of the target file in bytes.
     *
     * @return the file size in bytes
     * @throws IOException if an I/O error occurs while retrieving the size
     */
    public long getFileSize() throws IOException {
        return Files.size(filePath);
    }

}
