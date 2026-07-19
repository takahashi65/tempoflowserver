package org.example.tempoflowserver;

import tools.jackson.databind.ObjectMapper;
import java.io.File;

public class DataManager {

    public static void save(SaveData data) throws Exception {

        ObjectMapper mapper = new ObjectMapper();

        mapper.writerWithDefaultPrettyPrinter()
                .writeValue(new File("data.json"), data);
    }

    public static SaveData load() throws Exception {

        ObjectMapper mapper = new ObjectMapper();

        File file = new File("data.json");

        if (!file.exists()) {
            return new SaveData();
        }

        return mapper.readValue(file, SaveData.class);
    }
}