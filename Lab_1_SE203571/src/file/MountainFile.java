package file;

import java.io.BufferedReader;
import java.io.File;
import java.io.FileReader;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import model.Mountain;

public class MountainFile implements IFileIO<Mountain> {

    private final String FILE_NAME = "MountainList.csv";

    @Override
    public List<Mountain> readFromFile() {
        List<Mountain> mountains = new ArrayList<>();
        FileReader fr = null;
        try {
            File f = new File(FILE_NAME);
            if (!f.exists()) {
                System.out.println(FILE_NAME + " file not found!");
                return null;
            }
            fr = new FileReader(f);
            try ( BufferedReader br = new BufferedReader(fr)) {
                String temp;
                boolean firstLine = true;
                while ((temp = br.readLine()) != null) {
                    if (firstLine) {
                        firstLine = false;
                        continue;
                    } // skip phan header
                    Mountain m = dataToObject(temp);
                    if (m != null) {
                        mountains.add(m);
                    }
                }
            }
        } catch (NumberFormatException ex) {
            System.out.println("Error parsing employee data: " + ex.getMessage());
            return null;
        } catch (IOException ex) {
            System.out.println("Error loading employees: " + ex.getMessage());
            return null;
        } finally {
            try {
                if (fr != null) {
                    fr.close();
                }
            } catch (IOException ex) {
                System.out.println("Error loading employees: " + ex.getMessage());
                return null;
            }
        }
        return mountains;
    }

    private Mountain dataToObject(String text) {
        if (text == null || text.trim().isEmpty()) {
            return null;
        }
        String[] parts = text.split(",", 4);
        if (parts.length < 3) {
            return null;
        }
        String code = parts[0].trim();
        String name = parts[1].trim();
        String prov = parts[2].trim();
        String desc = (parts.length == 4) ? parts[3].trim() : "";
        return new Mountain(code, name, prov, desc);
    }

    @Override
    public boolean saveToFile(List<Mountain> list) {
        System.out.println("This feature is not avaiable for Mountains File!");
        return false;
    }

}
