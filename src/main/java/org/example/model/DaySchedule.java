package org.example.model;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import java.util.List;

@JsonIgnoreProperties(ignoreUnknown = true)
public class DaySchedule {

    private String name;
    private List<Lesson> lessons;

    public String getName() {
        return name;
    }

    public List<Lesson> getLessons() {
        return lessons;
    }
}