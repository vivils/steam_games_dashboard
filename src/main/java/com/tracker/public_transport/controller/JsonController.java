package com.tracker.public_transport.controller;

import com.tracker.public_transport.model.SiriResponse;
import com.tracker.public_transport.model.SiriWrapper;
import com.tracker.public_transport.service.JsonService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class JsonController {

    private final JsonService jsonService;

    @Autowired
    public JsonController(JsonService jsonService) {
        this.jsonService = jsonService;
    }

    @GetMapping("/parse-json")
    public ResponseEntity<SiriWrapper> parseJson() {
        try {
            SiriWrapper response = jsonService.parseJsonFile();
            return ResponseEntity.ok(response);
        } catch (Exception e) {
            e.printStackTrace();
            return ResponseEntity.internalServerError().build();
        }
    }
}