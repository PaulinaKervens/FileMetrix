package FileMetrix.Calculator;

import java.util.Objects;

/**
 * Class that adds count file sizes in bytes.
 */
public final class FileSizeCalculator {

    /**
     * No-arg constructor to avoid instantiation of this class.
     */
    private FileSizeCalculator() {
        throw new AssertionError(
                "Utility class cannot be instantiated..."
        );
    }

    /**
     * Adds up all file sizes in the given array and returns the total in bytes.
     *
     * @param fileSizes an array of non-negative file sizes in bytes
     * @return the combined size of all files in bytes (0 if the array is empty)
     * @throws NullPointerException     if fileSizes is null
     * @throws IllegalArgumentException if any file size is negative
     * @throws ArithmeticException      if the total exceeds the maximum long value
     */
    public static long calculateTotalSize(long[] fileSizes) {
        // Stop right away if no array was passed in.
        Objects.requireNonNull(fileSizes, "fileSizes must not be null");

        long totalBytes = 0L;

        for (long size : fileSizes) {
            // File sizes shouldn't be negative, so reject invalid entries early.
            if (size < 0L) {
                throw new IllegalArgumentException(
                        "File size must not be negative: " + size + " inside the array of size..."
                );
            }

            // Add the current file size and throw an error if it overflows long.
            totalBytes = Math.addExact(totalBytes, size);
        }

        return totalBytes;
    }
}