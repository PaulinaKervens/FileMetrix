package FileMetrix.IO;

import FileMetrix.Model.FileMetaData;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;

/**
 * Handle reading file contents.
 */
public class FileContentReader {

    /** Attribute that stores the file location **/
    private final Path filePath;



    public FileContentReader(Path filePath) throws IOException {
        if (filePath == null)
            throw new IllegalArgumentException("File path cannot be null...");

        this.filePath = filePath;

        if (!isValidFilePath())
            throw new FileNotFoundException("The file path has not been found, prior to send another one...");
        else
            retrieveMetadata();
    }

    public long retrieveFileSize() {
        return 1;
    }


    public FileMetaData retrieveMetadata() throws IOException {
        long fileSizeBytes = 0;
        byte[] fileSignature = new byte[0];
        String filename = filePath.getFileName().toString();
        String path = filePath.toString();
        String fileExtension = getFileExtension(filename);
        String filetype = String.valueOf(new FileFormatIdentificator(fileExtension, fileSignature).getFormatCategory());
        long lastModified = Files.getLastModifiedTime(filePath).toMillis();

        return new FileMetaData(filename, path, fileExtension, fileSizeBytes, lastModified, filetype);
    }


    private String getFileExtension(String filename) {
        if (filename.trim().isEmpty())
            throw new IllegalArgumentException("Filename cannot be empty");

        int dotIndex = filename.lastIndexOf('.');

        // Ignore files with no dot, hidden files (e.g., ".gitignore"), or trailing dots
        if (dotIndex <= 0 || dotIndex == filename.length() - 1)
            return "";

        return filename.substring(dotIndex + 1);
    }




    /**
     * Checks if {@code filePath} points to a regular file you can actually read.
     *
     * @return {@code true} if {@code filePath} is a readable regular file; otherwise {@code false}
     */
    public boolean isValidFilePath() {
        return Files.isRegularFile(filePath) && Files.isReadable(filePath);
    }


    /**
     * Method to access filename attribute data.
     *
     * @return filename data.
     */
    public Path getFilePath() {
        return filePath;
    }

}
