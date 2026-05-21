package com.cat;

import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.Map;

@Slf4j
@RestController
public class DemoController {


    @Value("${myapp.version}")
    private Integer version;

    @Value("${myapp.info}")
    private String info;

    @Value("${myapp.debug}")
    private Boolean debug;

    @Value("${myapp.port}")
    private Integer port;

    @GetMapping("/app")
    public Map<String, Object> getApp(){
        log.error("Error something... {}", version);
        return Map.of(
                "message", "Successfully",
                "version", version,
                "info", info,
                "port", port,
                "debug", debug

        );
    }
}


