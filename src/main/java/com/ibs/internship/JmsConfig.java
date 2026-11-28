package com.ibs.internship;

import jakarta.jms.ConnectionFactory;
import org.apache.activemq.ActiveMQConnectionFactory;

public class JmsConfig {

    private static final String BROKER_URL = "tcp://localhost:61616";
    private static final String LOGIN = "admin";
    private static final String PASSWORD = "admin";

    public ConnectionFactory getConnectionFactory(){
        return new ActiveMQConnectionFactory(LOGIN, PASSWORD, BROKER_URL);
    }

}
