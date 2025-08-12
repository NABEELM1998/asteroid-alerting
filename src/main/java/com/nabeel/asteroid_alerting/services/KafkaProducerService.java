package com.nabeel.asteroid_alerting.services;

import com.nabeel.asteroid_alerting.Model.NasaAPIResponse;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.kafka.support.SendResult;
import org.springframework.stereotype.Service;
import java.util.concurrent.CompletableFuture;

@Service
public class KafkaProducerService {

    private static final Logger LOGGER = LoggerFactory.getLogger(KafkaProducerService.class);
    private static final String ASTEROID_TOPIC = "HARMFUL_ASTEROIDS";
    private final KafkaTemplate<String,Object> kafkaTemplate;
    @Autowired
    public KafkaProducerService(KafkaTemplate<String,Object> kafkaTemplate){

        this.kafkaTemplate = kafkaTemplate;

    }


    public void sendToKafka(NasaAPIResponse nasaAPIResponse) {

       CompletableFuture<SendResult<String,Object>> future =  kafkaTemplate.send(ASTEROID_TOPIC,nasaAPIResponse);
       future.thenAccept(result->{
           LOGGER.info("Send to Kafka Successfully ");
       }).exceptionally(exception->{
           LOGGER.error("Exception Occurred {}",exception.getMessage());
           throw new RuntimeException("Exception occurred while sending to Kafka ",exception);
       });

    }
}
