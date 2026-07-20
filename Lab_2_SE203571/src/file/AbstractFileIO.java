package file;

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.File;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

public abstract class AbstractFileIO<T> implements IFileIO<T> {

    protected abstract String getFileName();

    protected abstract T dataToObject(String line);
    
    protected abstract String toFileString(T obj);

    @Override
    public List<T> readFromFile() {
        List<T> list = new ArrayList<>();
        File f = new File(getFileName());

        if (!f.exists()) {
            System.out.println("[Error] " + getFileName() + " not found. Starting with empty list.");
            return list;
        }

        try ( BufferedReader br = new BufferedReader(new FileReader(f))) {
            String line;
            while ((line = br.readLine()) != null) {
                line = line.trim();
                if (line.isEmpty()) {
                    continue;
                }

                T obj = dataToObject(line);
                if (obj == null) {
                    return null;
                }
                list.add(obj);
            }
        } catch (IOException e) {
            System.out.println("[Error] Cannot read " + getFileName() + ": " + e.getMessage());
            return null;
        }

        System.out.println("[Success] " + getFileName() + " loaded successfully.");
        return list;
    }

    @Override
    public boolean saveToFile(List<T> list) {
        try ( BufferedWriter bw = new BufferedWriter(new FileWriter(getFileName()))) {
            for (T obj : list) {
                bw.write(toFileString(obj));
                bw.newLine();
            }
            System.out.println("[Success] " + getFileName() + " saved successfully.");
            return true;
        } catch (IOException e) {
            System.out.println("[Error] Cannot save " + getFileName() + ": " + e.getMessage());
            return false;
        }
    }

}
