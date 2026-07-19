package org.example.tempoflowserver;

import tools.jackson.databind.ObjectMapper;

import java.nio.file.Path;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;

@RestController
public class HelloController {

    @GetMapping("/report")
    public dailyReport report() throws Exception {

        ObjectMapper mapper = new ObjectMapper();

        return mapper.readValue(
                java.nio.file.Path.of("data.json").toFile(),
                dailyReport.class
        );
    }

    @GetMapping("/previous")
    public dailyReport previous() throws Exception {

        ObjectMapper mapper = new ObjectMapper();

        return mapper.readValue(
                java.nio.file.Path.of("previousData.json").toFile(),
                dailyReport.class
        );
    }

    @PostMapping("/savePrevious")
    public void savePrevious(@RequestBody dailyReport report) throws Exception {

        ObjectMapper mapper = new ObjectMapper();

        mapper.writeValue(
                Path.of("previousData.json").toFile(),
                report
        );
    }
    @PostMapping("/save")
    public void save(@RequestBody SaveData data) throws Exception {
        DataManager.save(data);
    }
}