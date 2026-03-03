package com.klu.autowire;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

@Component
public class Certification {

    @Value("C101")
    private String id;

    @Value("Java Full Stack")
    private String name;

    @Value("12-Feb-2026")
    private String dateOfCompletion;

    public String toString() {
        return "Certification ID: " + id +
               ", Name: " + name +
               ", Date: " + dateOfCompletion;
    }
}
