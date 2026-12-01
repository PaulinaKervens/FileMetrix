package FileMetrix.Calculator;

import java.util.LinkedHashMap;
import java.util.Map;

/**
 * Utility class for converting raw byte counts into binary size units
 * powers of 1024.
 */
public final class ByteConverter {
    private static final long BYTES_PER_KB = 1024L;
    private static final long BYTES_PER_MB = BYTES_PER_KB * 1024L;
    private static final long BYTES_PER_GB = BYTES_PER_MB * 1024L;
    private static final long BYTES_PER_TB = BYTES_PER_GB * 1024L;

    /**
     * Prevents instantiation of this class.
     */
    private ByteConverter() {
        throw new AssertionError(
                "Utility class cannot be instantiated"
        );
    }

    /**
     * Converts a non-negative byte count into the largest matching binary unit
     * ("TB", "GB", "MB", "KB", or "B").
     *
     * @param bytes non-negative number of bytes to convert
     * @return a map containing the chosen unit label as the key and the converted
     *         size in that unit as the value
     * @throws IllegalArgumentException if {@code bytes} is negative
     */
    public static Map<String, Double> convert(long bytes) {
        if (bytes < 0) {
            throw new IllegalArgumentException("Byte size cannot be negative: " + bytes);
        }

        // Preserve deterministic entry order in the returned map.
        Map<String, Double> result = new LinkedHashMap<>();

        // Cast denominator to double so division produces a fractional unit value.
        if (bytes >= BYTES_PER_TB) {
            result.put("TB", bytes / (double) BYTES_PER_TB);
        } else if (bytes >= BYTES_PER_GB) {
            result.put("GB", bytes / (double) BYTES_PER_GB);
        } else if (bytes >= BYTES_PER_MB) {
            result.put("MB", bytes / (double) BYTES_PER_MB);
        } else if (bytes >= BYTES_PER_KB) {
            result.put("KB", bytes / (double) BYTES_PER_KB);
        } else {
            result.put("B", (double) bytes);
        }

        return result;
    }
}