package controller;

import file.IFileIO;
import file.StudentFile;
import java.util.ArrayList;
import java.util.List;
import model.Student;

public class StudentList {

    private List<Student> students = new ArrayList<>();
    private boolean isSaved = true;

    public StudentList() {
        students.clear(); // nay tranh bi trung lap noi dung
        StudentFile file = new StudentFile();
        if (file.readFromFile() != null) {
            students = file.readFromFile();
        } else {
            students = new ArrayList<>();
        }
    }

    public List<Student> getStudents() {
        return new ArrayList<>(students);
    }

    public boolean isSaved() {
        return isSaved;
    }

    // ──────────────────────── CRUD ──────────────────────── 
    public boolean add(Student x) {
        if (x == null) {
            return false;
        }
        students.add(x);
        isSaved = false;
        return true;
    }

    public boolean update(Student x) {
        boolean flag = false;
        if (x == null || x.getId() == null) {
            return flag;
        }
        Student studentUpdate = searchByID(x.getId());
        String name = x.getName();
        String phone = x.getPhone();
        String email = x.getEmail();
        String mountainCode = x.getMountainCode();
        double fee = x.getTuitionFee();
        if (!name.isEmpty()) {
            studentUpdate.setName(name);
            flag = true;
        }
        if (!phone.isEmpty()) {
            studentUpdate.setPhone(phone);
            flag = true;
        }
        if (!email.isEmpty()) {
            studentUpdate.setEmail(email);
            flag = true;
        }
        if (!mountainCode.isEmpty()) {
            studentUpdate.setMountainCode(mountainCode);
            flag = true;
        }
        if (x.getTuitionFee() != studentUpdate.getTuitionFee()) {
            studentUpdate.setTuitionFee(fee);
            flag = true;
        }
        if (flag) {
            isSaved = false;
        }

        return flag;
    }

    public boolean delete(String id) {
        Student s = searchByID(id);
        if (s != null) {
            students.remove(s);
            isSaved = false;
            return true;
        }
        return false;
    }

    public Student searchByID(String id) {
        if (id == null || id.trim().isEmpty()) {
            return null;
        }
        for (Student s : students) {
            if (s != null
                    && s.getId() != null
                    && s.getId().equalsIgnoreCase(id)) {
                return s;
            }
        }
        return null;
    }

    public ArrayList<Student> searchByName(String name) {
        ArrayList<Student> result = new ArrayList<>();
        if (name == null || name.trim().isEmpty()) {
            return result;
        }
        for (Student s : students) {
            if (s != null
                    && s.getName() != null
                    && s.getName().toLowerCase().contains(name.toLowerCase())) {
                result.add(s);
            }
        }
        return result;
    }

    // ──────────────────────── FILTER ────────────────────────
    public ArrayList<Student> filterByCampusCode(String campusCode) {
        ArrayList<Student> result = new ArrayList<>();
        for (Student s : students) {
            if (s.getCampusCode().equalsIgnoreCase(campusCode)) {
                result.add(s);
            }
        }
        return result;
    }

    // ──────────────────────── STATISTICS ────────────────────────
    public int countStudentsByMountain(String mountainCode) {
        int count = 0;
        for (Student s : students) {
            if (s.getMountainCode().equalsIgnoreCase(mountainCode)) {
                count++;
            }
        }
        return count;
    }

    public double getTotalFeeByMountain(String mountainCode) {
        double total = 0;
        for (Student s : students) {
            if (s.getMountainCode().equalsIgnoreCase(mountainCode)) {
                total += s.getTuitionFee();
            }
        }
        return total;
    }

    public void saveToFile() {
        IFileIO<Student> fileHelper = new StudentFile();
        boolean check = fileHelper.saveToFile(students);
        if (check) {
            isSaved = true;
        }

    }
}
