package com.techprimers.kafka.springbootkafkaconsumerexample.listener;

import com.techprimers.kafka.springbootkafkaconsumerexample.model.TransferMessage;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.kafka.support.Acknowledgment;
import org.springframework.stereotype.Service;

import java.util.Random;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

@Service
public class KafkaConsumer {

    private final ExecutorService executor =
            Executors.newFixedThreadPool(10);

    @KafkaListener(topics = "transfer-events", group = "group_id")
    public void consume(String evt) throws InterruptedException {
        executor.submit(() -> {
            try {
                Thread.sleep(50);
                System.out.println(evt);
            } catch (Exception e) {
                e.printStackTrace();
            }
        });
    }

}
