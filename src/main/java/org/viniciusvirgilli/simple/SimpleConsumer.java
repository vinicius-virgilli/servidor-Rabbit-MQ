package org.viniciusvirgilli.simple;

import jakarta.annotation.PostConstruct;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;
import java.util.logging.Logger;

@ApplicationScoped
public class SimpleConsumer {
    
    private static final Logger logger = Logger.getLogger(SimpleConsumer.class.getName());
    private final ScheduledExecutorService scheduler = Executors.newScheduledThreadPool(1);
    
    @Inject
    SimpleProducer producer;
    
    private int consumedCount = 0;
    
    @PostConstruct
    public void startAutoConsumer() {
        logger.info("Iniciando consumer automático para a fila DEV.QUEUE.1");
        
        // Inicia o consumer automático que verifica mensagens a cada 2 segundos
        scheduler.scheduleAtFixedRate(() -> {
            try {
                String message = producer.consumeMessage();
                if (message != null) {
                    consumedCount++;
                    logger.info("Consumer automático consumiu mensagem: " + message + " (Total consumido: " + consumedCount + ")");
                    
                    // Aqui você pode processar a mensagem como necessário
                    processMessage(message);
                }
            } catch (Exception e) {
                logger.severe("Erro no consumer automático: " + e.getMessage());
            }
        }, 0, 2, TimeUnit.SECONDS);
    }
    
    private void processMessage(String message) {
        // Simula o processamento da mensagem
        logger.info("Processando mensagem da fila DEV.QUEUE.1: " + message);
        
        // Aqui você pode adicionar sua lógica de processamento
        // Por exemplo: salvar no banco, chamar outro serviço, etc.
    }
    
    public String consumeMessage() {
        return producer.consumeMessage();
    }
    
    public int getMessageCount() {
        return producer.getMessageCount();
    }
    
    public int getConsumedCount() {
        return consumedCount;
    }
}