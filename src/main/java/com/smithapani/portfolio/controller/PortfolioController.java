package com.smithapani.portfolio.controller;

import com.smithapani.portfolio.model.Models.*;
import com.smithapani.portfolio.service.PortfolioService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api")
public class PortfolioController {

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
}
