package org.example.communityequipmentlendingsystemm;

import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.databind.SerializationFeature;
import com.fasterxml.jackson.datatype.jsr310.JavaTimeModule;

import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

public class JsonFileManager {
    //private final ObjectMapper objectMapper = new ObjectMapper();
    private final ObjectMapper objectMapper = new ObjectMapper()
            .registerModule(new JavaTimeModule())
            .disable(SerializationFeature.WRITE_DATES_AS_TIMESTAMPS);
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
    public void saveLoans(List<LoanRecord> loans, File file) {
        try {
            File parent = file.getParentFile();

            if (parent != null && !parent.exists()) {
                parent.mkdirs();
            }

            List<LoanData> loanDataList = new ArrayList<>();

            for (LoanRecord loan : loans) {
                loanDataList.add(new LoanData(loan));
            }

            objectMapper.writeValue(file, loanDataList);

        } catch (IOException e) {
            e.printStackTrace();
        }
    }
    public List<LoanData> loadLoans(File file) {
        try {
            return objectMapper.readValue(
                    file,
                    new TypeReference<List<LoanData>>() {}
            );

        } catch (IOException e) {
            e.printStackTrace();
            return new ArrayList<>();
        }
    }

}
