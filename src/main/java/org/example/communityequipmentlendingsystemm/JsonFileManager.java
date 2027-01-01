package org.example.communityequipmentlendingsystemm;

import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;

import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

public class JsonFileManager {
    private final ObjectMapper objectMapper = new ObjectMapper();
    public void saveBorrowers(List<Borrower> borrowers, File file) {
        try{
            objectMapper.writeValue(file, borrowers);
        }catch(IOException e){
            e.printStackTrace();
        }
    }
    public List<Borrower> loadBorrowers(File file) {
        try {
            return objectMapper.readValue(
                    file,
                    new TypeReference<List<Borrower>>() {}
            );
        } catch (IOException e) {
            e.printStackTrace();
            return new ArrayList<>();
        }
    }
    public void saveEquipments(List<Equipment> equipments, File file) {
        try {
            File parent = file.getParentFile();

            if (parent != null && !parent.exists()) {
                parent.mkdirs();
            }

            objectMapper.writeValue(file, equipments);

        } catch (IOException e) {
            e.printStackTrace();
        }
    }
    public List<Equipment> loadEquipments(File file) {
        try{
            return objectMapper.readValue(
                    file,
                    new TypeReference<List<Equipment>>() {}
            );
        }catch(IOException e){
            e.printStackTrace();
            return new ArrayList<>();
        }
    }
}
