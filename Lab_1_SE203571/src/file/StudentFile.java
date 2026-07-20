package file;

import java.io.EOFException;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.util.ArrayList;
import java.util.List;
import model.Student;

public class StudentFile implements IFileIO<Student> {

    private final String FILE_NAME = "registrations.dat";

    //Update: use try-with resource
    @Override
    public List<Student> readFromFile() {
    List<Student> students = new ArrayList<>();
        try (
            FileInputStream fis = new FileInputStream(FILE_NAME);  
            ObjectInputStream ois = new ObjectInputStream(fis)) {
            while (true) {
                try {
                    Student s = (Student) ois.readObject();
                    students.add(s);
                } catch (EOFException e) {
                    // end of file
                    break;
                }
            }

        } catch (FileNotFoundException e) {
            System.out.println("File not found: " + FILE_NAME);
            return null;
        } catch (IOException e) {
            System.out.println("Error reading file: " + e.getMessage());
            return null;
        } catch (ClassNotFoundException e) {
            System.out.println("Class not found while reading student data.");
            return null;
        } return students;
    }

    @Override
    public boolean saveToFile(List<Student> list) {
        File f = new File(FILE_NAME);
        try (
                 FileOutputStream fos = new FileOutputStream(f);  ObjectOutputStream oos = new ObjectOutputStream(fos)) {
            for (Student s : list) {
                oos.writeObject(s);
            }
            System.out.println("Successfully saved to " + FILE_NAME);
            return true;

        } catch (IOException e) {
            System.out.println("Error saving file " + FILE_NAME + ": " + e.getMessage());
        } return true;
    }

  
}
