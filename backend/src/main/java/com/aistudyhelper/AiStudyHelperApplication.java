package com.aistudyhelper;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

/**
 * AI Study Helper - A Multi-Model Explanation Tool for Students.
 * CSIS 3275 Software Engineering project.
 *
 * Sends the same student question to three AI models, combines the responses
 * into one plain-language summary, adds practice questions, and shows where
 * the models agree and differ.
 */
@SpringBootApplication
public class AiStudyHelperApplication {

    public static void main(String[] args) {
        SpringApplication.run(AiStudyHelperApplication.class, args);
    }
}
