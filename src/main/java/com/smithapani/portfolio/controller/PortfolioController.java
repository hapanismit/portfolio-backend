package com.smithapani.portfolio.controller;

import com.smithapani.portfolio.model.Models.*;
import com.smithapani.portfolio.service.PortfolioService;
import jakarta.validation.Valid;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api")
public class PortfolioController {

    private static final Logger log = LoggerFactory.getLogger(PortfolioController.class);

    private final PortfolioService service;

    public PortfolioController(PortfolioService service) {
        this.service = service;
    }

    /** Everything in one call — what the React app uses on load. */
    @GetMapping("/portfolio")
    public Portfolio portfolio() {
        return service.getPortfolio();
    }

    @GetMapping("/profile")
    public Profile profile() {
        return service.getPortfolio().profile();
    }

    @GetMapping("/skills")
    public List<SkillGroup> skills() {
        return service.getPortfolio().skills();
    }

    @GetMapping("/experience")
    public List<Experience> experience() {
        return service.getPortfolio().experience();
    }

    @GetMapping("/education")
    public List<Education> education() {
        return service.getPortfolio().education();
    }

    /** Contact form. Currently just logs; hook up email (spring-boot-starter-mail) later. */
    @PostMapping("/contact")
    public ResponseEntity<Map<String, String>> contact(@Valid @RequestBody ContactMessage message) {
        log.info("Contact message from {} <{}>: {}", message.name(), message.email(), message.message());
        return ResponseEntity.ok(Map.of("status", "received"));
    }
}
