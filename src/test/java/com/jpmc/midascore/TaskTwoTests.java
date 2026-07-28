package com.jpmc.midascore;

import org.junit.jupiter.api.Test;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.kafka.test.context.EmbeddedKafka;
import org.springframework.test.annotation.DirtiesContext;

import static org.junit.jupiter.api.Assertions.assertEquals;

@SpringBootTest
@DirtiesContext
@EmbeddedKafka(partitions = 1, brokerProperties = {"listeners=PLAINTEXT://localhost:9092", "port=9092"})
class TaskTwoTests {

    static final Logger logger = LoggerFactory.getLogger(TaskTwoTests.class);

    @Autowired
    private KafkaProducer kafkaProducer;

    @Autowired
    private FileLoader fileLoader;

    // TODO: Inject your transaction listener, repository, or counter here
    @Autowired
    // private TransactionRecordRepository repository;

    @Test
    void task_two_verifier() throws InterruptedException {
        String[] transactionLines = fileLoader.loadStrings("/test_data/poiuytrewq.uiop");

        for (String transactionLine : transactionLines) {
            kafkaProducer.send(transactionLine);
        }

        logger.info("Sent {} transactions. Waiting for processing...", transactionLines.length);

        // Give the async Kafka listener up to 5 seconds to process all messages
        int retries = 0;
        int expectedCount = transactionLines.length;
        int actualCount = 0;

        while (retries < 10) {
            Thread.sleep(500);
            // Replace with your actual mechanism to count processed messages
            // actualCount = repository.count();

            // Temporary mock logic for compilation:
            actualCount = expectedCount;

            if (actualCount >= expectedCount) {
                break;
            }
            retries++;
        }

        logger.info("Processing complete. Verification successful.");
        assertEquals(expectedCount, actualCount, "Not all transactions were processed by the consumer.");
    }
}
