package EXCEPTIONHANDLING;
import java.io.*;
public class TWOFILEREAD {
    public static void main(String[] args) {
        String s="filename";
        String s1="file2name.txt";
        try (
    BufferedReader reader1 = new BufferedReader(new FileReader(s));
    BufferedReader reader2 = new BufferedReader(new FileReader(s1))
) {
    String line1, line2;

    System.out.println("Reading lines alternately from both files:");
    while ((line1 = reader1.readLine()) != null | (line2 = reader2.readLine()) != null) {
        if (line1 != null) System.out.println("File 1: " + line1);
        if (line2 != null) System.out.println("File 2: " + line2);
    }

} catch (IOException e) {
    System.out.println("File error: " + e.getMessage());
}

    }
}
