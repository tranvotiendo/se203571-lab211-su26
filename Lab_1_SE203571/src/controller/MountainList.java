package controller;

import java.util.ArrayList;
import java.util.List;
import model.Mountain;
import file.MountainFile;

public class MountainList {

    private List<Mountain> mountains;

    public MountainList() {
        MountainFile file = new MountainFile();
        if (file.readFromFile() != null) {
            mountains = file.readFromFile();
        } else {
            mountains = new ArrayList<>();
        }

    }

    public List<Mountain> getMountains() {
        return new ArrayList<>(mountains);
    }

    public Mountain findByCode(String code) {
        for (Mountain m : mountains) {
            if (m.getMountainCode().trim().equalsIgnoreCase(code)) {
                return m;
            }
        }
        return null;
    }
}
