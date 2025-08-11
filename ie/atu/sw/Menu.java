package ie.atu.sw;



import java.util.Scanner;

/**
 * Handles the command-line menu interaction with the user.
 * Gets input for file paths, mode selection, and calls encoding/decoding.
 */
public class Menu {

    private Scanner scanner;
    private String mappingFilePath = "./encodings-10000.csv";
    private String inputFilePath;
    private String outputFilePath = "./out.txt";
    private boolean isEncodingMode = true;

    private String[] words; // Loaded from MappingLoader
    private int[] codes;

    public Menu() {
        scanner = new Scanner(System.in);
    }

    /**
     * Displays the main menu and processes user choices.
     */
    public void showMainMenu() {
        loadMappingFile();

        while (true) {
            System.out.println("\n=== Text Encoding Application ===");
            System.out.println("1) Specify Mapping File (current: " + mappingFilePath + ")");
            System.out.println("2) Specify Input File (current: " + (inputFilePath == null ? "Not set" : inputFilePath) + ")");
            System.out.println("3) Specify Output File (current: " + outputFilePath + ")");
            System.out.println("4) Switch to " + (isEncodingMode ? "Decoding" : "Encoding") + " Mode");
            System.out.println("5) Start " + (isEncodingMode ? "Encoding" : "Decoding"));
            System.out.println("6) Quit");
            System.out.print("Select option [1-6]: ");

            String choice = scanner.nextLine();

            switch (choice) {
                case "1":
                    specifyMappingFile();
                    break;
                case "2":
                    specifyInputFile();
                    break;
                case "3":
                    specifyOutputFile();
                    break;
                case "4":
                    toggleMode();
                    break;
                case "5":
                    if (validateFiles()) {
                        processFile();
                    }
                    break;
                case "6":
                    System.out.println("Exiting application. Goodbye!");
                    scanner.close();
                    return;
                default:
                    System.out.println("Invalid option. Please select a number from 1 to 6.");
            }
        }
    }

    private void specifyMappingFile() {
        System.out.print("Enter path to mapping CSV file: ");
        String path = scanner.nextLine();
        if (!path.isBlank()) {
            mappingFilePath = path;
            loadMappingFile();
        }
    }

    private void specifyInputFile() {
        System.out.print("Enter path to input text file: ");
        String path = scanner.nextLine();
        if (!path.isBlank()) {
            inputFilePath = path;
        }
    }

    private void specifyOutputFile() {
        System.out.print("Enter path to output file: ");
        String path = scanner.nextLine();
        if (!path.isBlank()) {
            outputFilePath = path;
        }
    }

    private void toggleMode() {
        isEncodingMode = !isEncodingMode;
        System.out.println("Switched to " + (isEncodingMode ? "Encoding" : "Decoding") + " mode.");
    }

    private boolean validateFiles() {
        if (words == null || codes == null) {
            System.out.println("Mapping data not loaded. Please specify a valid mapping file.");
            return false;
        }
        if (inputFilePath == null || inputFilePath.isBlank()) {
            System.out.println("Input file path not specified.");
            return false;
        }
        if (outputFilePath == null || outputFilePath.isBlank()) {
            System.out.println("Output file path not specified.");
            return false;
        }
        return true;
    }

    private void loadMappingFile() {
        try {
            MappingLoader loader = new MappingLoader();
            loader.loadMapping(mappingFilePath);
            words = loader.getWords();
            codes = loader.getCodes();
            System.out.println("Mapping file loaded successfully. Entries: " + words.length);
        } catch (Exception e) {
            System.out.println("Failed to load mapping file: " + e.getMessage());
            words = null;
            codes = null;
        }
    }

    private void processFile() {
        try {
            if (isEncodingMode) {
                Encoder encoder = new Encoder(words, codes);
                encoder.encodeFile(inputFilePath, outputFilePath);
            } else {
                Decoder decoder = new Decoder(words, codes);
                decoder.decodeFile(inputFilePath, outputFilePath);
            }
            System.out.println((isEncodingMode ? "Encoding" : "Decoding") + " completed successfully.");
        } catch (Exception e) {
            System.out.println("Error during processing: " + e.getMessage());
            e.printStackTrace();
        }
    }
}
