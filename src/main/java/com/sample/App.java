package com.sample;

import com.fasterxml.jackson.databind.ObjectMapper;

public class App {

    private final ObjectMapper mapper = new ObjectMapper();

    public String greet(String name) {
        return "Hello " + name;
    }

    public ObjectMapper getMapper() {
        return mapper;
    }

    public static void main(String[] args) {
        System.out.println(new App().greet("World"));
    }
}