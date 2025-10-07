package org.viniciusvirgilli.config;

import javax.jms.*;
import com.ibm.mq.jms.MQConnectionFactory;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.enterprise.inject.Produces;
import jakarta.inject.Singleton;
import lombok.extern.slf4j.Slf4j;
import org.eclipse.microprofile.config.inject.ConfigProperty;

@ApplicationScoped
@Slf4j
public class IBMMQConfig {

    @ConfigProperty(name = "ibmmq.host")
    String host;

    @ConfigProperty(name = "ibmmq.port")
    int port;

    @ConfigProperty(name = "ibmmq.queue-manager")
    String queueManager;

    @ConfigProperty(name = "ibmmq.channel")
    String channel;

    @ConfigProperty(name = "ibmmq.username")
    String username;

    @ConfigProperty(name = "ibmmq.password")
    String password;

    @Produces
    @Singleton
    public MQConnectionFactory createConnectionFactory() {
        try {
            log.info("Configurando IBM MQ ConnectionFactory...");
            log.info("Host: {}, Port: {}, Queue Manager: {}, Channel: {}", 
                    host, port, queueManager, channel);

            MQConnectionFactory mqConnectionFactory = new MQConnectionFactory();
            
            // Configurações básicas de conexão
            mqConnectionFactory.setHostName(host);
            mqConnectionFactory.setPort(port);
            mqConnectionFactory.setQueueManager(queueManager);
            mqConnectionFactory.setChannel(channel);
            
            // Configurações de transporte TCP
            mqConnectionFactory.setTransportType(1); // TCP transport
            
            // Configurações de autenticação usando propriedades string
            mqConnectionFactory.setStringProperty("XMSC_USERID", username);
            mqConnectionFactory.setStringProperty("XMSC_PASSWORD", password);
            
            // Configurações de conexão para reconexão automática
            mqConnectionFactory.setIntProperty("XMSC_CONNECTION_MODE", 1); // Reconnect mode
            
            log.info("IBM MQ ConnectionFactory configurado com sucesso");
            
            // Retorna diretamente o MQConnectionFactory
            return mqConnectionFactory;
            
        } catch (Exception e) {
            log.error("Erro ao configurar IBM MQ ConnectionFactory: {}", e.getMessage(), e);
            throw new RuntimeException("Falha na configuração do IBM MQ ConnectionFactory", e);
        }
    }
}