
package com.ibs.internship;

import jakarta.jms.Connection;
import jakarta.jms.ConnectionFactory;
import jakarta.jms.JMSException;
import jakarta.jms.Message;
import jakarta.jms.MessageConsumer;
import jakarta.jms.MessageProducer;
import jakarta.jms.Queue;
import jakarta.jms.Session;

public class MessageTransferClient {


    private static final String SOURCE_QUEUE = "queue1";
    private static final String TARGET_QUEUE = "queue2";


    public void start() throws JMSException {

        JmsConfig config = new JmsConfig();
        ConnectionFactory connectionFactory = config.getConnectionFactory();

        try (Connection connection = connectionFactory.createConnection();
             Session session = connection.createSession(
                     true,
                     Session.SESSION_TRANSACTED
             )) {

            Queue sourceQueue = session.createQueue(SOURCE_QUEUE);
            Queue targetQueue = session.createQueue(TARGET_QUEUE);

            try (MessageConsumer consumer = session.createConsumer(sourceQueue);
                 MessageProducer producer = session.createProducer(targetQueue)) {

                connection.start();
                transferMessages(consumer, producer, session);

            }
        }
    }

    private void transferMessages(
            MessageConsumer consumer,
            MessageProducer producer,
            Session session
    ) throws JMSException {

        while (true) {

            Message message = consumer.receive();
            if (message == null) {
                continue;
            }
            System.out.println("Получено сообщение из queue1");
            try {
                producer.send(message);
                session.commit();
                System.out.println("Сообщение успешно отправлено в queue2");
            } catch (JMSException e) {
                try {
                    session.rollback();
                } catch (JMSException rollbackException) {
                    e.addSuppressed(rollbackException);
                }
                throw e;
            }

        }
    }

}
