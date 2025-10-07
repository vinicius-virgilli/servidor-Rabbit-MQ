package org.viniciusvirgilli.simple;

import jakarta.enterprise.context.ApplicationScoped;
import java.util.ArrayList;
import java.util.List;
import java.util.logging.Logger;

@ApplicationScoped
public class SimpleProducer {
    
    private static final Logger logger = Logger.getLogger(SimpleProducer.class.getName());
    private final List<String> messageQueue = new ArrayList<>();
    
    public void sendMessage(String messageText) {
        synchronized (messageQueue) {
            messageQueue.add(messageText);
            logger.info("Mensagem adicionada à fila DEV.QUEUE.1: " + messageText + " (Total na fila: " + messageQueue.size() + ")");
        }
    }
    
    public String consumeMessage() {
        synchronized (messageQueue) {
            if (!messageQueue.isEmpty()) {
                String message = messageQueue.remove(0); // FIFO
                logger.info("Mensagem consumida da fila DEV.QUEUE.1: " + message + " (Restam na fila: " + messageQueue.size() + ")");
                return message;
            }
            return null;
        }
    }
    
    public int getMessageCount() {
        synchronized (messageQueue) {
            return messageQueue.size();
        }
    }
    
    public List<String> getAllMessages() {
        synchronized (messageQueue) {
            return new ArrayList<>(messageQueue);
        }
    }
}