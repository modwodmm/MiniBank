package com.modwodmm.minibank;

import tools.jackson.core.type.TypeReference;
import tools.jackson.databind.ObjectMapper;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.ArrayList;
import java.util.List;

public class DataManager {

    private final ObjectMapper mapper = new ObjectMapper();
    private final Path path;

    public DataManager(){
        String appData = System.getenv("APPDATA");
        if(appData == null || appData.isBlank()){
            throw new IllegalStateException("APPDATA not found!");
        }
        path = Paths.get(appData, "MiniBank", "data", "accounts.json");
        initializeFile();
    }

    public void initializeFile(){
        try{
            Files.createDirectories(path.getParent());
            if(Files.notExists(path)){
                Files.writeString(path, "[]");
            }
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }

    public void save(List<Account> accounts){
        mapper.writeValue(path.toFile(), accounts);
    }

    public List<Account> load(){
        return mapper.readValue(path.toFile(), new TypeReference<List<Account>>(){});
    }

}
