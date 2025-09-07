package messageapi.service;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Service;

@Service
public class KafkaConsumerService {
    private static final Logger LOG = LoggerFactory.getLogger(KafkaConsumerService.class);

    @Value("${kafka.user.name}")
    private String name;

    private final String topic = "my-topic";

    @KafkaListener(topics = topic, groupId = "group_id")
    public void consume(String message) {
       LOG.info("Received message from: {}: {}", name, message);
    }
}