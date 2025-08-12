package com.nabeel.asteroid_alerting.services;

import com.nabeel.asteroid_alerting.Model.NasaAPIResponse;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

import java.time.LocalDate;
import java.util.HashMap;
import java.util.Map;

@Service
public class NASAAPIClient {

    @Value("${nasa.neows.url}")
    private String apiURL;
    @Value("${api.key}")
    private String APIKey;
    private final RestTemplate restTemplate;

    @Autowired
    public NASAAPIClient(RestTemplate restTemplate){
        this.restTemplate = restTemplate;
    }

    public NasaAPIResponse getAsteroids(LocalDate startDate, LocalDate endDate){

        Map<String,Object> requestParams = new HashMap<>();
        requestParams.put("start_date",startDate);
        requestParams.put("end_date",endDate);
        requestParams.put("api_key",APIKey);

        return restTemplate.getForObject(apiURL, NasaAPIResponse.class,requestParams);

    }

}
