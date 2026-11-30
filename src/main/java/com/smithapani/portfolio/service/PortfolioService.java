package com.smithapani.portfolio.service;

import com.smithapani.portfolio.model.Models.*;
import org.springframework.stereotype.Service;

import java.util.List;

/**
 * Holds portfolio content. Data is in-memory for now; swap for a database
 * (e.g. Spring Data JPA + MySQL) later without changing the controller.
 */
@Service
public class PortfolioService {

    private final Portfolio portfolio = new Portfolio(
            new Profile(
                    "Smit Hapani",
                    "Front Office Software Engineer — Java & Spring",
                    "New Jersey, USA",
                    "hapanismit@gmail.com",
                    "(201) 554-8960",
                    "https://www.linkedin.com/in/smithapani/",
                    "Software Engineer with 5+ years of experience in investment banking technology, "
                            + "specialising in Front Office development within the Rates domain at Barclays. "
                            + "I design and build scalable, high-performance Java and Spring applications for "
                            + "electronic trade capture, turning complex front-office requirements into robust systems."),
            List.of(
                    new SkillGroup("Languages", List.of("Java", "Python", "Groovy", "JavaScript")),
                    new SkillGroup("Frameworks", List.of("Spring", "Hibernate", "Java Collections", "Grails")),
                    new SkillGroup("Technologies", List.of("RESTful APIs", "HTML5", "CSS3", "jQuery")),
                    new SkillGroup("Databases", List.of("Oracle SQL", "MySQL")),
                    new SkillGroup("Tools", List.of("JIRA", "GitLab CI/CD", "Docker", "GitHub", "Claude Code"))),
            List.of(
                    new Experience(
                            "Barclays Services Corp",
                            "New Jersey",
                            List.of(new Role("Front Office Software Developer (Trade Capture Workflow)", "Sep 2022 – Present")),
                            List.of(
                                    "Cut trade-capture latency by 73% by diagnosing and fixing bottlenecks in legacy applications, reducing downstream delays at peak trading hours.",
                                    "Owned end-to-end design and delivery of booking workflows for swaps, swaptions and cap/floor trades.",
                                    "Integrated front, middle and back office systems across the full trade lifecycle on a distributed trading platform.",
                                    "Optimised Java/Spring report-generation applications, significantly reducing report generation time.",
                                    "Provide production support for live trading systems during New York hours and take part in disaster-recovery validation.")),
                    new Experience(
                            "New Jersey Institute of Technology",
                            "New Jersey",
                            List.of(
                                    new Role("Application Developer (CRM & Student Information Systems)", "Jan 2022 – Sep 2022"),
                                    new Role("Programmer Analyst (CRM & Student Information Systems)", "Nov 2021 – Jan 2022")),
                            List.of(
                                    "Designed and maintained Java/Groovy web applications using Grails, Spring Boot MVC and Angular.",
                                    "Built REST APIs, web services and microservices for data persistence across applications."))),
            List.of(
                    new Education("New Jersey Institute of Technology", "New Jersey",
                            "Master of Science in Computer Science", "Sep 2019 – May 2021"),
                    new Education("K J Somaiya College of Engineering", "Mumbai",
                            "Bachelor of Technology in Information Technology", "Jul 2014 – May 2018")),
            List.of(
                    new Publication("Automated Attendance System Using Image Processing", "IEEE",
                            "https://ieeexplore.ieee.org/document/8697824")));

    public Portfolio getPortfolio() {
        return portfolio;
    }
}
