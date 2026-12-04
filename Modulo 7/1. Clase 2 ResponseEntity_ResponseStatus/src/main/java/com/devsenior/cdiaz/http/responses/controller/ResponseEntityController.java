package com.devsenior.cdiaz.http.responses.controller;

import java.net.URI;
import java.util.List;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import com.devsenior.cdiaz.http.responses.dto.SumaResponse;

@RestController
@RequestMapping("/api/response-entity")
public class ResponseEntityController {

    @GetMapping("/string-list")
    public ResponseEntity<List<String>> getListOfString() {
        return ResponseEntity.created(URI.create("/list/1"))
                .body(List.of("Hola", "Mundo", "Cesar"));
    }

    @GetMapping("/suma/{num1}/{num2}")
    public ResponseEntity<SumaResponse> getSuma(@PathVariable String num1, @PathVariable String num2) {

        return ResponseEntity.ok().body(
                SumaResponse.builder()
                        .isError(false)
                        .value(Integer.valueOf(num1) + Integer.valueOf(num2))
                        .build());

    }

}