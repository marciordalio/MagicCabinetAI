package com.MagicAI.MagicCabinetAI.controller;

import com.MagicAI.MagicCabinetAI.service.ClaudeService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import reactor.core.publisher.Mono;

@RestController
@RequestMapping("/generate")
public class ClaudeController {

    private ClaudeService cloudeService;

    public ClaudeController(ClaudeService cloudeService) {
        this.cloudeService = cloudeService;
    }

    @PostMapping()
    public Mono<ResponseEntity<String>> genaretePrompt (@RequestBody String prompt){
        return cloudeService
                .enviarMensagem(prompt)
                .map(x->
                        ResponseEntity
                                .status(HttpStatus.OK)
                                .body(x)
                ).defaultIfEmpty(ResponseEntity.noContent().build());
    }

}
