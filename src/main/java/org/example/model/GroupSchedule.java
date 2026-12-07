package org.example.model;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import java.util.Map;

@JsonIgnoreProperties(ignoreUnknown = true)
public class GroupSchedule {

    private Map<String, DaySchedule> days;

    public Map<String, DaySchedule> getDays() {
        return days;
    }
}