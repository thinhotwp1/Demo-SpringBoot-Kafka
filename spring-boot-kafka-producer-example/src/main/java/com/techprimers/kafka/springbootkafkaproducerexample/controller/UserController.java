package com.techprimers.kafka.springbootkafkaproducerexample.controller;

import com.techprimers.kafka.springbootkafkaproducerexample.model.TransferMessage;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.web.bind.annotation.*;

import java.util.Random;
import java.util.UUID;

@RestController
@RequestMapping("kafka")
public class UserController {

    @Autowired
    private KafkaTemplate<String, TransferMessage> kafkaTemplate;

    private static final String TOPIC = "transfer-events";

    @GetMapping("/publish")
    public String post(@RequestParam String transferId, @RequestParam String payload) {

        kafkaTemplate.send(TOPIC, transferId, new TransferMessage(UUID.randomUUID().toString(),
                "TransferSucceeded",
                transferId,
                null,
                System.currentTimeMillis(),
                payload
        ));


        return "Published successfully";
    }
}
