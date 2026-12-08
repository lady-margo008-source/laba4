package org.example.service;

import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.example.model.GroupSchedule;
import org.springframework.stereotype.Component;
import org.springframework.web.client.RestTemplate;

import java.util.Map;

@Component
public class EtuScheduleClient {

    private final String apiUrl = "https://" + "digital.etu.ru" + "/api/mobile/schedule?groupNumber=";;
    private final RestTemplate restTemplate;
    private final ObjectMapper objectMapper;

    public EtuScheduleClient() {
        this.restTemplate = new RestTemplate();
        this.objectMapper = new ObjectMapper();
    }

    public GroupSchedule fetchSchedule(String groupNumber) {
        try {
            String url = apiUrl + groupNumber.trim();
            System.out.println("ПРОВЕРКА URL: [" + url + "]");
            String jsonResponse = restTemplate.getForObject(url, String.class);

            if (jsonResponse == null || jsonResponse.isEmpty() || jsonResponse.equals("[]") || jsonResponse.equals("{}")) {
                return null;
            }

            Map<String, GroupSchedule> scheduleMap = objectMapper.readValue(
                    jsonResponse,
                    new TypeReference<Map<String, GroupSchedule>>() {}
            );

            return scheduleMap.get(groupNumber.trim());
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }
}