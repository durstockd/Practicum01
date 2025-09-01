import java.io.BufferedWriter;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.StandardOpenOption;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class ProductWriter {
    private static String sanitize(String s) { return s.replace(",", " ").trim(); }

    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        List<String> rows = new ArrayList<>();

        System.out.println("=== ProductWriter ===");
        boolean addMore;
        do {
            String id = sanitize(SafeInput.getNonZeroLenString(in, "ID"));
            String name = sanitize(SafeInput.getNonZeroLenString(in, "Name"));
            String desc = sanitize(SafeInput.getNonZeroLenString(in, "Description"));
            double cost = SafeInput.getDouble(in, "Cost (number)");

            String row = String.format("%s, %s, %s, %.1f", id, name, desc, cost);
            rows.add(row);
            System.out.println("Captured: " + row);

            addMore = SafeInput.getYNConfirm(in, "Add another product?");
        } while (addMore);

        String fileName = SafeInput.getNonZeroLenString(in, "Output file name (e.g., ProductTestData.txt)");
        if (!fileName.toLowerCase().endsWith(".txt")) fileName += ".txt";

        Path out = Path.of(fileName);
        try (BufferedWriter w = Files.newBufferedWriter(out,
                StandardOpenOption.CREATE, StandardOpenOption.TRUNCATE_EXISTING, StandardOpenOption.WRITE)) {
            for (String r : rows) { w.write(r); w.newLine(); }
            System.out.println("Saved " + rows.size() + " record(s) to: " + out.toAbsolutePath());
        } catch (IOException e) {
            System.err.println("ERROR writing file: " + e.getMessage());
        }
        System.out.println("Done.");
    }
}