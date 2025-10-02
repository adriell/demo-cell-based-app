package com.hacklab.democellbasedapp;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.client.RestTemplate;

import java.time.Instant;
import java.util.Map;

@RestController
@RequestMapping("/internal")
public class CellController {

    private final RestTemplate restTemplate = new RestTemplate();

    @Value("$CELL_NAME:UNKNOW")
    private String cellName;

    @GetMapping("/{id}")
    public Map<Sting, object> handle(@PathVariable("id") String id){
        return Map.of(
                "cell", cellName,
                "id", id
                "timestamp", Instant.now()
        );
    }


    @GetMapping("/data/{id}")
    public String data(@PathVariable String id) {
        return "Resposta da instância local com ID: " + id;
    }
}