package util;

import model.Student;
import java.io.*;
import java.util.*;

public class FileUtil {
    private static final String FILE_PATH = "data/students.txt";

public static List<Student> loadStudents() {
    List<Student> list = new ArrayList<>();
    File file = new File(FILE_PATH);

    if (!file.exists()) {
        return list;
    }

    try (BufferedReader br = new BufferedReader(new FileReader(file))) {
        String line;
        while ((line = br.readLine()) != null) {
            list.add(Student.fromString(line));
        }
    } catch (IOException e) {
        e.printStackTrace();
    }

    return list;
}
public static void saveStudents(List<Student> students) {
    try (BufferedWriter bw = new BufferedWriter(new FileWriter(FILE_PATH))) {
        for (Student s : students) {
            bw.write(s.toString());
            bw.newLine();
        }
    } catch (IOException e) {
        e.printStackTrace();
    }
}
}
