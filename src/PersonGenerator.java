import java.io.BufferedWriter;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.Scanner;

public class PersonGenerator {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        ArrayList<String> people = new ArrayList<>();
        boolean more = true;

        while (more) {
            String id = SafeInput.getNonZeroLenString(in, "Enter ID");
            String first = SafeInput.getNonZeroLenString(in, "Enter First Name");
            String last = SafeInput.getNonZeroLenString(in, "Enter Last Name");
            String title = SafeInput.getNonZeroLenString(in, "Enter Title");
            int yob = SafeInput.getRangedInt(in, "Enter Year of Birth", 1940, 2010);

            people.add(String.format("%s, %s, %s, %s, %d", id, first, last, title, yob));
            more = SafeInput.getYNConfirm(in, "Add another person?");
        }

        String fileName = SafeInput.getNonZeroLenString(in, "Enter file name to save (e.g., PersonTestData.txt)");
        try (BufferedWriter writer = Files.newBufferedWriter(Path.of(fileName))) {
            for (String rec : people) {
                writer.write(rec);
                writer.newLine();
            }
            System.out.println("Data saved to " + fileName);
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}
