//package com.example.rest.kafka;
//
//import org.slf4j.Logger;
//import org.slf4j.LoggerFactory;
//import org.springframework.kafka.core.KafkaTemplate;
//import org.springframework.stereotype.Service;
//
//@Service
//public class KafkaProducer {
//
//    private static final Logger log = LoggerFactory.getLogger(KafkaProducer.class);
//
//    private final KafkaTemplate<String, String> kafkaTemplate;
//
//    public KafkaProducer(KafkaTemplate<String, String> kafkaTemplate) {
//        this.kafkaTemplate = kafkaTemplate;
//    }
//
//    public void sendMessage(String message) {
//        kafkaTemplate.send("course", message)
//                .whenComplete((result, ex) -> {
//                    if (ex == null) {
//                        log.info("SENT topic={}, partition={}, offset={}, value={}",
//                                result.getRecordMetadata().topic(),
//                                result.getRecordMetadata().partition(),
//                                result.getRecordMetadata().offset(),
//                                message);
//                    } else {
//                        log.error("ERROR while sending message={}", message, ex);
//                    }
//                });
//    }
//}