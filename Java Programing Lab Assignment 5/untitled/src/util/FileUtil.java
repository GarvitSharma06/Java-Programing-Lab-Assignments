package util;

import model.Student;

import java.io.*;
import java.util.ArrayList;
import java.util.List;

public class FileUtil {

    public static List<Student> load(String filename) {
        List<Student> list = new ArrayList<>();
        try (BufferedReader br = new BufferedReader(new FileReader(filename))) {
            String line;
            while ((line = br.readLine()) != null) {
                list.add(Student.fromCsv(line));
            }
        } catch (Exception e) {
            System.out.println("File not found or error reading.");
        }
        return list;
    }

    public static boolean save(String filename, List<Student> list) {
        try (BufferedWriter bw = new BufferedWriter(new FileWriter(filename))) {
            for (Student s : list) {
                bw.write(s.toCsv());
                bw.newLine();
            }
            return true;
        } catch (Exception e) {
            System.out.println("Error saving file.");
            return false;
        }
    }
    // RandomAccessFile demonstration
    public static String readLineAt(String filename, long pos) {
        try (RandomAccessFile raf = new RandomAccessFile(filename, "r")) {
            if (pos < 0 || pos >= raf.length()) return null;

            raf.seek(pos);

            // If not at the start, skip partial line
            if (pos != 0) raf.readLine();

            String line = raf.readLine();
            if (line == null) return null;

            // Convert encoding
            return new String(line.getBytes("ISO-8859-1"), "UTF-8");

        } catch (Exception e) {
            System.out.println("RandomAccessFile error: " + e.getMessage());
            return null;
        }
    }

}
