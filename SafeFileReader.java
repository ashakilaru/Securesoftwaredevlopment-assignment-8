import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;

public class SafeFileReader {

    public static void main(String[] args) {
        String fileName = "data.txt"; // file to read
        readFileSafely(fileName);
    }

    public static void readFileSafely(String filePath) {
        try (BufferedReader br = new BufferedReader(new FileReader(filePath))) {
            String line;
            System.out.println("Reading file contents:");
            while ((line = br.readLine()) != null) {
                System.out.println(line);
            }
        } 
        catch (IOException e) {
            System.err.println("Error: Unable to read the file \"" + filePath + "\".");
            System.err.println("Reason: " + e.getMessage());

            logError(e);
            provideDefaultBehavior();
        }
    }

    private static void logError(Exception e) {
        System.err.println("Logging error for further analysis: " + e);
    }

    private static void provideDefaultBehavior() {
        System.out.println("Using default configuration instead of file data.");
    }
}
