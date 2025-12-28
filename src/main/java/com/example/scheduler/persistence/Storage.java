package com.example.scheduler.persistence;

import java.io.*;
import java.util.ArrayList;
import java.util.List;

/** Simple file storage using Java Serialization */
public final class Storage {
    private Storage() {}

    public static <T extends Serializable> void saveObject(String filename, T obj) throws IOException {
        try (ObjectOutputStream oos = new ObjectOutputStream(new FileOutputStream(filename))) { //fileOutputstream open/create file
            oos.writeObject(obj);
        } //loads object (single user ) and storing in user.dat file
    }//oos write entire java object into the file

    @SuppressWarnings("unchecked")
    public static <T> T loadObject(String filename, Class<T> cls) throws IOException, ClassNotFoundException {
        File f = new File(filename);
        if (!f.exists()) return null;
        try (ObjectInputStream ois = new ObjectInputStream(new FileInputStream(filename))) {
            return (T) ois.readObject();
        }
    }
    // loading from the user.dat

    public static <T extends Serializable> void saveList(String filename, List<T> list) throws IOException {
        saveObject(filename, new ArrayList<>(list));
    }
    //saving multiple user
    //It simply copies the list and passes it to saveObject()

    @SuppressWarnings("unchecked")
    public static <T> List<T> loadList(String filename) throws IOException, ClassNotFoundException {
        File f = new File(filename);
        if (!f.exists()) return List.of();
        try (ObjectInputStream ois = new ObjectInputStream(new FileInputStream(filename))) {
            return (List<T>) ois.readObject();
        } // loading multiple users 
        //It reads the list back from the file and returns it.
    }
}
