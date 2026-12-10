package com.myhealth.api.configurations;

import java.util.UUID;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import com.hivemq.client.mqtt.MqttClient;
import com.hivemq.client.mqtt.mqtt5.Mqtt5Client;

@Configuration
public class Mqtt {
  @Value("${mqtt.host}")
  private String host;

  @Value("${mqtt.port}")
  private int port;

  @Bean
  public Mqtt5Client getClient() {
    return MqttClient.builder()
        .identifier(UUID.randomUUID().toString())
        .serverHost(host)
        .serverPort(port)
        .automaticReconnectWithDefaultConfig()
        .useMqttVersion5()
        .buildAsync();
  }

}
