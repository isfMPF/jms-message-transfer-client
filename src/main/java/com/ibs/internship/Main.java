package com.ibs.internship;


import jakarta.jms.JMSException;

import java.util.logging.Level;

public class Main {
    public static void main(String[] args) throws JMSException {
        MessageTransferClient client = new MessageTransferClient();
        try {
            client.start();
        } catch (JMSException e) {

        }
    }
}