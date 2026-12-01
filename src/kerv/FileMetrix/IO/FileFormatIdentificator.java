package FileMetrix.IO;

import java.util.Arrays;
import java.util.HashMap;
import java.util.Locale;
import java.util.Map;


/**
 * Class that identify the correct file format by checking the signature
 * of that file passing by {@link FileContentReader}.
 */
public class FileFormatIdentificator {

    /** Extension extracted from the filename */
    private final String extension;

    /** Actual signature read from the file */
    private final byte[] signatures;

    /** Detected format based on the actual file signature */
    private final String detectedFormat;

    /** Whether the actual file format matches the filename extension */
    private final boolean matchedFormatExtension;

    /** Format category of the detected file */
    private final FormatCategory formatCategory;

    /** Maps canonical format names to their expected signatures */
    private static final Map<String, byte[]> formatSignatures = initializeFormatSignatures();

    public enum FormatCategory { IMAGE, VIDEO, AUDIO, DOCUMENT, ARCHIVE, EXECUTABLE, UNKNOWN }


    /** File format signatures */
    private static final byte[] PDF_SIGNATURE = { 0x25, 0x50, 0x44, 0x46 };
    private static final byte[] PNG_SIGNATURE = { (byte) 0x89, 0x50, 0x4E, 0x47, 0x0D, 0x0A, 0x1A, 0x0A };
    private static final byte[] JPEG_SIGNATURE = { (byte) 0xFF, (byte) 0xD8, (byte) 0xFF };
    private static final byte[] GIF_SIGNATURE = { 0x47, 0x49, 0x46, 0x38 };
    private static final byte[] ZIP_SIGNATURE = { 0x50, 0x4B, 0x03, 0x04 };
    private static final byte[] RAR_SIGNATURE = { 0x52, 0x61, 0x72, 0x21, 0x1A, 0x07, 0x00 };
    private static final byte[] GZIP_SIGNATURE = { 0x1F, (byte) 0x8B };
    private static final byte[] BMP_SIGNATURE = { 0x42, 0x4D };
    private static final byte[] TIFF_SIGNATURE = { 0x49, 0x49, 0x2A, 0x00 };
    private static final byte[] MP3_SIGNATURE = { 0x49, 0x44, 0x33 };
    private static final byte[] WAV_SIGNATURE = { 0x52, 0x49, 0x46, 0x46 };
    private static final byte[] EXE_SIGNATURE = { 0x4D, 0x5A };


    /**
     * Creates a format matcher using a file extension and its leading bytes.
     *
     * @param extension  file extension without a leading dot
     * @param signatures actual bytes read from the beginning of the file
     */
    public FileFormatIdentificator(String extension, byte[] signatures) {
        // Check for a valid extension argument
        if (extension == null || extension.isBlank())
            throw new IllegalArgumentException("Extension must not be null or blank.");
        // Check for a valid signatures array argument
        if (signatures == null || signatures.length == 0)
            throw new IllegalArgumentException("Signatures must contain at least one byte.");

        // initialize all attributes
        this.extension = extension.trim().toLowerCase(Locale.ROOT);
        this.signatures = signatures.clone();
        this.detectedFormat = detectFormat();
        this.matchedFormatExtension = matchesExtension(this.detectedFormat, this.extension);
        this.formatCategory = resolveCategory(this.detectedFormat);
    }


    /**
     * Initializes the known file signatures.
     */
    private static Map<String, byte[]> initializeFormatSignatures() {
        Map<String, byte[]> formats = new HashMap<>();
        formats.put("pdf", PDF_SIGNATURE);
        formats.put("png", PNG_SIGNATURE);
        formats.put("jpeg", JPEG_SIGNATURE);
        formats.put("gif", GIF_SIGNATURE);
        formats.put("rar", RAR_SIGNATURE);
        formats.put("gzip", GZIP_SIGNATURE);
        formats.put("zip", ZIP_SIGNATURE);
        formats.put("bmp", BMP_SIGNATURE);
        formats.put("mp3", MP3_SIGNATURE);
        formats.put("wav", WAV_SIGNATURE);
        formats.put("exe", EXE_SIGNATURE);
        formats.put("tiff", TIFF_SIGNATURE);
        return Map.copyOf(formats); // Use copyOf() to prevent change from the HashMap
    }


    /**
     * Detects the actual file format using its leading bytes.
     *
     * @return detected format or UNKNOWN
     */
    public String detectFormat() {
        // Retrieve the HashMap data
        for (Map.Entry<String, byte[]> entry : formatSignatures.entrySet()) {
            // Store the value extracted from the HahMap
            byte[] expectedSignature = entry.getValue();

            // Skip if the actual signature is shorter than expected.
            if (signatures.length < expectedSignature.length)
                continue;

            // Compare only the expected signature's bytes.
            if (Arrays.equals(
                    expectedSignature, 0, expectedSignature.length,
                    signatures, 0, expectedSignature.length)) {
                return entry.getKey();
            }
        }
        return "UNKNOWN";
    }


    /**
     * Checks whether the detected format matches the filename extension.
     */
    private static boolean matchesExtension(String detectedFormat, String extension) {
        // condition for an unknown format
        if (detectedFormat.equals("UNKNOWN"))
            return false;

        return switch (detectedFormat) {
            case "jpeg" -> extension.equals("jpeg") || extension.equals("jpg");
            case "tiff" -> extension.equals("tiff") || extension.equals("tif");
            case "gzip" -> extension.equals("gzip") || extension.equals("gz");
            default -> detectedFormat.equals(extension);
        };
    }


    /**
     * Returns whether the detected format matches the filename extension.
     */
    public boolean matchesExtension() {
        return matchedFormatExtension;
    }


    /**
     * Returns the detected file format.
     */
    public String getDetectedFormat() {
        return detectedFormat;
    }


    /**
     * Returns the format category.
     */
    public FormatCategory getFormatCategory() {
        return formatCategory;
    }


    /**
     * Determines the category of the detected format.
     */
    private FormatCategory resolveCategory(String detectedFormat) {
        return switch (detectedFormat) {
            case "png", "jpeg", "gif", "bmp", "tiff" -> FormatCategory.IMAGE;
            case "mp3", "wav" -> FormatCategory.AUDIO;
            case "pdf" -> FormatCategory.DOCUMENT;
            case "zip", "rar", "gzip" -> FormatCategory.ARCHIVE;
            case "exe" -> FormatCategory.EXECUTABLE;
            default -> FormatCategory.UNKNOWN;
        };
    }

}
