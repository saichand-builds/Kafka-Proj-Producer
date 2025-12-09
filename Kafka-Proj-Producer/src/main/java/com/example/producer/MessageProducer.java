package com.example.producer;

import java.util.Properties;

import org.apache.kafka.clients.producer.KafkaProducer;
import org.apache.kafka.clients.producer.ProducerConfig;
import org.apache.kafka.clients.producer.ProducerRecord;
import org.apache.kafka.common.serialization.StringSerializer;

public class MessageProducer {

	public static void main(String[] args) {
		// create connection properties as k=V in java.util.properties class obj
		Properties prop = new Properties();
		prop.put(ProducerConfig.BOOTSTRAP_SERVERS_CONFIG, "localhost:9092");
		prop.put(ProducerConfig.KEY_SERIALIZER_CLASS_CONFIG, StringSerializer.class.getName());
		prop.put(ProducerConfig.VALUE_SERIALIZER_CLASS_CONFIG, StringSerializer.class.getName());

		// create Kafka producer object

		KafkaProducer<String, String> producer = new KafkaProducer<String, String>(prop);
	
		// create Kafka produer record obj to representing the message

		String msg = "Welcome to the Kafka Message";
		String topicName = "TCP-OFT1";

		ProducerRecord<String, String> record = new ProducerRecord<String, String>(topicName, msg);

		// send the Message
		producer.send(record);
		// flush the message
		producer.flush();
		// close
		producer.close();

		System.out.println("Message delivered");

	}
}
