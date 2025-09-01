import javax.swing.*;
import java.io.BufferedReader;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.io.File;
import java.util.ArrayList;
import java.util.List;

public class PersonReader {
    private static class Person {
        String id, first, last, title; int yob;
        Person(String id, String first, String last, String title, int yob) {
            this.id = id; this.first = first; this.last = last; this.title = title; this.yob = yob;
        }
    }

    public static void main(String[] args) throws Exception {
        System.setProperty("java.awt.headless", "false");
        UIManager.setLookAndFeel(UIManager.getSystemLookAndFeelClassName());

        final Path[] chosen = new Path[1];

        SwingUtilities.invokeAndWait(() -> {
            JFileChooser chooser = new JFileChooser(new File(System.getProperty("user.dir")));
            chooser.setDialogTitle("Select Person file (e.g., PersonTestData.txt)");
            JDialog parent = new JDialog((JFrame) null, "Select File", true);
            parent.setAlwaysOnTop(true);
            parent.setLocationRelativeTo(null);
            parent.setVisible(true);
            int result = chooser.showOpenDialog(parent);
            parent.dispose();
            if (result == JFileChooser.APPROVE_OPTION) {
                chosen[0] = chooser.getSelectedFile().toPath();
            }
        });

        if (chosen[0] == null) {
            System.out.println("No file selected. Exiting.");
            return;
        }

        Path file = chosen[0];
        System.out.println("Reading: " + file.toAbsolutePath());

        List<Person> rows = new ArrayList<>();
        try (BufferedReader br = Files.newBufferedReader(file)) {
            String line;
            while ((line = br.readLine()) != null) {
                if (line.trim().isEmpty()) continue;
                String[] parts = line.split(",");
                if (parts.length < 5) continue;
                String id = parts[0].trim();
                String first = parts[1].trim();
                String last = parts[2].trim();
                String title = parts[3].trim();
                int yob;
                try { yob = Integer.parseInt(parts[4].trim()); } catch (NumberFormatException e) { continue; }
                rows.add(new Person(id, first, last, title, yob));
            }
        } catch (IOException e) {
            System.err.println("ERROR reading file: " + e.getMessage());
            return;
        }

        String header = String.format("%-8s  %-12s  %-12s  %-6s  %s", "ID#", "Firstname", "Lastname", "Title", "YOB");
        String rule = "=".repeat(header.length());
        System.out.println();
        System.out.println(header);
        System.out.println(rule);
        for (Person p : rows) {
            System.out.printf("%-8s  %-12s  %-12s  %-6s  %4d%n", p.id, p.first, p.last, p.title, p.yob);
        }
        System.out.println();
        System.out.println("Records displayed: " + rows.size());
    }
}