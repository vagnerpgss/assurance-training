package com.example.demo; // Ajuste para o pacote do seu projeto

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import java.time.ZonedDateTime;
import java.time.format.DateTimeFormatter;
import java.util.LinkedHashMap;
import java.util.Map;

@RestController
public class HealthController {

    @GetMapping("/health")
    public Map<String, String> getHealth() {
        Map<String, String> status = new LinkedHashMap<>();

        // Captura o timestamp atual formatado no padrão brasileiro
        String timestampAtual = ZonedDateTime.now()
                .format(DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm:ss XXX"));

        status.put("status", "UP");
        status.put("Desenvolvedor", "Vagner Pontes");
        status.put("timestamp", timestampAtual);
        return status;
    }
}