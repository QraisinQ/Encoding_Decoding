package ie.atu.sw;

import java.io.BufferedReader;
import java.io.FileReader;

/**
 * Loads the encoding mappings from a CSV file into arrays.
 * Assumes CSV file format: one entry per line: word_or_suffix (string),code (int).
 */
public class MappingLoader {

    private static final int MAX_ENTRIES = 10000;
    private String[] words = new String[MAX_ENTRIES];
    private int[] codes = new int[MAX_ENTRIES];
    private int count = 0;

    /**
     * Reads the mapping CSV file and fills the words and codes arrays.
     * @param filePath Path to encodings-10000.csv file.
     * @throws Exception If file reading fails or format is invalid.
     */
    public void loadMapping(String filePath) throws Exception {
        try (BufferedReader br = new BufferedReader(new FileReader(filePath))) {
            String line;
            count = 0;
            while ((line = br.readLine()) != null && count < MAX_ENTRIES) {
                line = line.trim();
                if (line.isEmpty()) continue;

                String[] parts = line.split(",");
                if (parts.length != 2) {
                    throw new Exception("Invalid mapping format at line " + (count + 1) + ": " + line);
                }

                String word = parts[0];
                int code;
                try {
                    code = Integer.parseInt(parts[1].trim());
                } catch (NumberFormatException e) {
                    throw new Exception("Invalid code format at line " + (count + 1) + ": " + parts[1]);
                }

                words[count] = word;
                codes[count] = code;
                count++;
            }
        }
    }

    /**
     * @return array containing only the loaded words
     */
    public String[] getWords() {
        String[] result = new String[count];
        System.arraycopy(words, 0, result, 0, count);
        return result;
    }

    /**
     * @return array containing only the loaded codes
     */
    public int[] getCodes() {
        int[] result = new int[count];
        System.arraycopy(codes, 0, result, 0, count);
        return result;
    }
}
