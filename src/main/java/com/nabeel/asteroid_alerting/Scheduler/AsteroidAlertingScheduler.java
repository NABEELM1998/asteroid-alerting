package com.nabeel.asteroid_alerting.Scheduler;

import com.nabeel.asteroid_alerting.Model.NasaAPIResponse;
import com.nabeel.asteroid_alerting.services.NASAAPIClient;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;
import org.slf4j.Logger;

import java.time.LocalDate;

@Component
public class AsteroidAlertingScheduler {

    private static final Logger LOGGER = LoggerFactory.getLogger(AsteroidAlertingScheduler.class);
    private NASAAPIClient nasaapiClient;
    @Autowired
    public AsteroidAlertingScheduler(NASAAPIClient nasaapiClient){
        this.nasaapiClient = nasaapiClient;
    }

    @Scheduled( cron = "0 23 13 * * *")
    public void checkForAsteroids(){

        LocalDate startDate = LocalDate.now().plusDays(7);
        LocalDate endDate = startDate.plusDays(7);
           NasaAPIResponse nasaAPIResponse =  nasaapiClient.getAsteroids(startDate,endDate);
        LOGGER.debug("Response Received from NASA API {} ",nasaAPIResponse);
    }

}
