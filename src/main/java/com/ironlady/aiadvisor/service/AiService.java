package com.ironlady.aiadvisor.service;

import org.springframework.stereotype.Service;

@Service
public class AiService {

    public String getResponse(String message) {

        message = message.toLowerCase();

        if (message.contains("program")) {
            return "Iron Lady offers leadership and career programs for women. "
                 + "Please tell me if you are a fresher or an experienced professional.";
        }

        if (message.contains("fresher")) {
            return "For freshers, Iron Lady provides foundation leadership programs "
                 + "with mentorship and career guidance.";
        }

        if (message.contains("experienced")) {
            return "For experienced professionals, Iron Lady offers advanced leadership "
                 + "and career growth programs.";
        }

        if (message.contains("fees")) {
            return "Program fees vary based on the course. "
                 + "Our team will guide you through the enrollment process.";
        }

        if (message.contains("enroll") || message.contains("apply")) {
            return "You can enroll by registering on the Iron Lady website. "
                 + "Our team will contact you for the next steps.";
        }

        return "Welcome to Iron Lady! Please share your career goal or experience level.";
    }
}



