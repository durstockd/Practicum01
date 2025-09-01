
import java.io.BufferedWriter;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.StandardOpenOption;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class PersonGenerator {
    private static String sanitize(String s) {
        return s.replace(",", " ").trim();
    }

    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        List<String> rows = new ArrayList<>();

        System.out.println("=== PersonGenerator ===");
        System.out.println("Enter one person per loop: ID, First, Last, Title, YearOfBirth.");
        System.out.println("Type carefully — fields cannot contain commas.");

        boolean addMore;
        do {
            String id = sanitize(SafeInput.getNonZeroLenString(in, "ID"));
            String first = sanitize(SafeInput.getNonZeroLenString(in, "First name"));
            String last = sanitize(SafeInput.getNonZeroLenString(in, "Last name"));
            String title = sanitize(SafeInput.getNonZeroLenString(in, "Title (Mr., Ms., Dr., etc.)"));

            int yob = SafeInput.getInt(in, "Year of Birth (int)");

            String row = String.format("%s, %s, %s, %s, %d", id, first, last, title, yob);
            rows.add(row);

            System.out.println("Captured: " + row);

            addMore = SafeInput.getYNConfirm(in, "Add another person?");
        } while (addMore);

        String fileName = SafeInput.getNonZeroLenString(in, "Output file name (e.g., PersonTestData.txt)");
        if (!fileName.toLowerCase().endsWith(".txt")) {
            fileName = fileName + ".txt";
        }

        Path out = Path.of(fileName);

        try (BufferedWriter writer = Files.newBufferedWriter(
                out,
                StandardOpenOption.CREATE,
                StandardOpenOption.TRUNCATE_EXISTING,
                StandardOpenOption.WRITE)) {

            for (String r : rows) {
                writer.write(r);
                writer.newLine();
            }
            System.out.println("Saved " + rows.size() + " record(s) to: " + out.toAbsolutePath());

        } catch (IOException e) {
            System.err.println("ERROR writing file: " + e.getMessage());
        }

        System.out.println("Done.");
    }
}
