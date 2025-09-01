import javax.swing.JFileChooser;
import javax.swing.UIManager;
import java.io.BufferedReader;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.List;

public class ProductReader {

    private static class Product {
        String id, name, desc;
        double cost;
        Product(String id, String name, String desc, double cost) {
            this.id = id; this.name = name; this.desc = desc; this.cost = cost;
        }
    }

    public static void main(String[] args) {
        try { UIManager.setLookAndFeel(UIManager.getSystemLookAndFeelClassName()); } catch (Exception ignored) {}

        System.out.println("=== ProductReader ===");

        JFileChooser chooser = new JFileChooser();
        chooser.setDialogTitle("Select Product file (e.g., ProductTestData.txt)");
        int result = chooser.showOpenDialog(null);
        if (result != JFileChooser.APPROVE_OPTION) {
            System.out.println("No file selected. Exiting.");
            return;
        }

        Path file = chooser.getSelectedFile().toPath();
        System.out.println("Reading: " + file.toAbsolutePath());

        List<Product> rows = new ArrayList<>();
        try (BufferedReader br = Files.newBufferedReader(file)) {
            String line;
            int lineNo = 0;
            while ((line = br.readLine()) != null) {
                lineNo++;
                if (line.trim().isEmpty()) continue;
                String[] parts = line.split(",");
                if (parts.length < 4) continue;
                String id = parts[0].trim();
                String name = parts[1].trim();
                String desc = parts[2].trim();
                double cost;
                try { cost = Double.parseDouble(parts[3].trim()); } catch (NumberFormatException nfe) { continue; }
                rows.add(new Product(id, name, desc, cost));
            }
        } catch (IOException e) {
            System.err.println("ERROR reading file: " + e.getMessage());
            return;
        }

        String header = String.format("%-8s  %-14s  %-32s  %s", "ID#", "Name", "Description", "Cost");
        String rule = "=".repeat(header.length());
        System.out.println();
        System.out.println(header);
        System.out.println(rule);

        for (Product p : rows) {
            System.out.printf("%-8s  %-14s  %-32s  %.1f%n",
                    p.id, p.name, p.desc, p.cost);
        }

        System.out.println();
        System.out.println("Records displayed: " + rows.size());
    }
}