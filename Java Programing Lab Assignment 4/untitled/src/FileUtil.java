import java.io.*;
import java.util.ArrayList;
import java.util.List;

public class FileUtil {

    // Load all students from CSV file (one student per line)
    public static List<Student> loadStudents(String filename) {
        List<Student> list = new ArrayList<>();
        File f = new File(filename);
        if (!f.exists()) return list; // return empty if file not present
        try (BufferedReader br = new BufferedReader(new FileReader(f))) {
            String line;
            while ((line = br.readLine()) != null) {
                if (line.trim().isEmpty()) continue;
                Student s = Student.fromCsv(line);
                if (s != null) list.add(s);
            }
        } catch (IOException e) {
            System.out.println("Error reading file: " + e.getMessage());
        }
        return list;
    }

    // Save all students (overwrite)
    public static boolean saveStudents(String filename, List<Student> students) {
        File f = new File(filename);
        try (BufferedWriter bw = new BufferedWriter(new FileWriter(f, false))) {
            for (Student s : students) {
                bw.write(s.toCsv());
                bw.newLine();
            }
            return true;
        } catch (IOException e) {
            System.out.println("Error writing file: " + e.getMessage());
            return false;
        }
    }

    // Demonstrate RandomAccessFile usage: read line at approximate byte position
    // Note: CSV lines can be variable-length so this is a simple demonstration:
    public static String readLineAt(String filename, long bytePosition) {
        try (RandomAccessFile raf = new RandomAccessFile(filename, "r")) {
            if (bytePosition < 0 || bytePosition >= raf.length()) return null;
            raf.seek(bytePosition);
            // If mid-line, skip partial until line break
            if (bytePosition != 0) raf.readLine(); // discard partial
            String line = raf.readLine(); // read full line as bytes -> ISO-8859-1
            if (line == null) return null;
            // convert from ISO-8859-1 to proper String
            return new String(line.getBytes("ISO-8859-1"), "UTF-8");
        } catch (IOException e) {
            System.out.println("RandomAccessFile error: " + e.getMessage());
            return null;
        }
    }

    // Get simple file attributes (size, readable/writable)
    public static void printFileAttributes(String filename) {
        File f = new File(filename);
        if (!f.exists()) {
            System.out.println("File does not exist: " + filename);
            return;
        }
        System.out.println("File: " + f.getName());
        System.out.println("Path: " + f.getAbsolutePath());
        System.out.println("Size: " + f.length() + " bytes");
        System.out.println("Readable: " + f.canRead());
        System.out.println("Writable: " + f.canWrite());
        System.out.println("Last Modified: " + new java.util.Date(f.lastModified()));
    }
}
