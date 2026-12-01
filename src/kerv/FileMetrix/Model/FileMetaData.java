package FileMetrix.Model;

/**
 * Class that represents information about a file.
 */
public class FileMetaData {

    /** Original file name. */
    private final String fileName;

    /** Path to the file on disk. */
    private final String filePath;

    /** File extension without a leading dot (for example mp4, pdf, txt, mov, docx). */
    private final String fileExtension;

    /** Original file size in bytes. */
    private final long fileSizeBytes;

    /** Last modification timestamp in epoch milliseconds. */
    private final long lastModified;

    /** Broad media category (for example, video, image, document). */
    private final String fileType;

    /**
     * Parameterized constructor that initializes all attributes.
     *
     * @param fileName Original name of the file.
     * @param filePath Path to the file on disk.
     * @param fileExtension File extension without the dot.
     * @param fileSizeBytes Original file size in bytes.
     * @param lastModified Last modification time in milliseconds.
     * @param fileType File category (text, image, video, audio).
     * @throws IllegalArgumentException if required metadata is invalid.
     */
    public FileMetaData(String fileName, String filePath,
                        String fileExtension, long fileSizeBytes,
                        long lastModified, String fileType) {

        if (fileName == null || fileName.trim().isEmpty()) {
            throw new IllegalArgumentException("File name cannot be null or empty.");
        }

        if (filePath == null || filePath.trim().isEmpty()) {
            throw new IllegalArgumentException("File path cannot be null or empty.");
        }

        if (fileExtension == null) {
            throw new IllegalArgumentException("File extension cannot be null.");
        }

        if (fileSizeBytes < 0) {
            throw new IllegalArgumentException("File size cannot be negative.");
        }

        if (lastModified < 0) {
            throw new IllegalArgumentException("Last modified timestamp cannot be negative.");
        }

        if (fileType == null || fileType.trim().isEmpty()) {
            throw new IllegalArgumentException("File type cannot be null or empty.");
        }

        this.fileName = fileName;
        this.filePath = filePath;
        this.fileExtension = fileExtension;
        this.fileSizeBytes = fileSizeBytes;
        this.lastModified = lastModified;
        this.fileType = fileType;
    }


    // ------  Getters  --------
    public String getFileName() { return fileName; }
    public String getFilePath() { return filePath; }
    public String getFileExtension() { return fileExtension; }
    public long getLastModified() { return lastModified; }
    public String getFileType() { return fileType; }
}