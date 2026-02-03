package com.tracker.public_transport.service;


import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.databind.DeserializationFeature;
import com.tracker.public_transport.model.SiriWrapper;
import org.springframework.core.io.ClassPathResource;
import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ResponseBody;
import java.io.InputStream;
import java.net.URL;

@Service
public class JsonService {

    public SiriWrapper parseJsonFile() throws Exception {
        ObjectMapper objectMapper = new ObjectMapper();
        objectMapper.configure(DeserializationFeature.FAIL_ON_UNKNOWN_PROPERTIES, false);

        //InputStream inputStream = new ClassPathResource("nysse-data2.json").getInputStream();
        URL url = new URL("http://data.itsfactory.fi/siriaccess/vm/json");
        InputStream inputStream = url.openStream();
        return objectMapper.readValue(inputStream, SiriWrapper.class);
    }
    @GetMapping("/test")
    @ResponseBody
    public String test() {
        return "Controller is working!";
    }
}