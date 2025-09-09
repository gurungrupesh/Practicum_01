import javax.swing.*;
import java.io.BufferedReader;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;


public class ProductReader {
    public static void main(String[] args) {
        JFileChooser chooser = new JFileChooser();
        if (chooser.showOpenDialog(null) == JFileChooser.APPROVE_OPTION) {
            Path file = chooser.getSelectedFile().toPath();
            System.out.printf("%-8s %-15s %-30s %-8s%n", "ID#", "Name", "Description", "Cost");
            System.out.println("====================================================================");
            try (BufferedReader reader = Files.newBufferedReader(file)) {
                String line;
                while ((line = reader.readLine()) != null) {
                    String[] parts = line.split(",\\s*");
                    if (parts.length == 4) {
                        System.out.printf("%-8s %-15s %-30s $%-8s%n",
                                parts[0], parts[1], parts[2], parts[3]);
                    }
                }
            } catch (IOException e) {
                e.printStackTrace();
            }
        }
    }
}
