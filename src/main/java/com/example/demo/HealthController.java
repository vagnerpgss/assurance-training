package com.example.demo; // Ajuste para o pacote do seu projeto

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import java.time.ZoneId;
import java.time.ZonedDateTime;
import java.time.format.DateTimeFormatter;
import java.util.LinkedHashMap;
import java.util.Map;

@RestController
public class HealthController {

    @GetMapping("/health")
    public Map<String, String> getHealth() {
        Map<String, String> status = new LinkedHashMap<>();

        // Força o fuso horário explicitamente para o de Brasília (America/Sao_Paulo)
        String timestampBrasilia = ZonedDateTime.now(ZoneId.of("America/Sao_Paulo"))
                .format(DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm:ss XXX"));

        status.put("status", "UP");
        status.put("developer", "Vagner Pontes");
        status.put("timestamp", timestampBrasilia);
        return status;
    }
}