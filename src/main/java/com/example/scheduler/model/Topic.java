package com.example.scheduler.model;

import java.io.Serializable;

public class Topic implements Serializable {
    private static final long serialVersionUID = 1L;
    private final String name;

    public Topic(String name) {
        if (name == null || name.isBlank()) throw new IllegalArgumentException("Topic name required");
        this.name = name.trim();
    }

    public String getName() { return name; }

    @Override
    public String toString() { return name; }
}
