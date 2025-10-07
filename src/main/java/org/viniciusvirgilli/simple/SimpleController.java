package org.viniciusvirgilli.simple;

import jakarta.inject.Inject;
import jakarta.ws.rs.*;
import jakarta.ws.rs.core.MediaType;
import jakarta.ws.rs.core.Response;
import lombok.extern.slf4j.Slf4j;
import java.util.Map;

@Path("/simple")
@Produces(MediaType.APPLICATION_JSON)
@Consumes(MediaType.APPLICATION_JSON)
@Slf4j
public class SimpleController {

    @Inject
    SimpleProducer producer;

    @Inject
    SimpleConsumer consumer;

    @POST
    @Path("/send")
    @Consumes(MediaType.TEXT_PLAIN)
    public Response sendMessage(String message) {
        try {
            producer.sendMessage(message);
            return Response.ok()
                    .entity("{\"status\":\"success\",\"message\":\"Mensagem enviada com sucesso\"}")
                    .build();
        } catch (Exception e) {
            log.error("Erro ao enviar mensagem: {}", e.getMessage(), e);
            return Response.status(Response.Status.INTERNAL_SERVER_ERROR)
                    .entity("{\"status\":\"error\",\"message\":\"" + e.getMessage() + "\"}")
                    .build();
        }
    }

    @GET
    @Path("/consume")
    public Response consumeMessage() {
        try {
            String message = consumer.consumeMessage();
            return Response.ok()
                    .entity("{\"status\":\"success\",\"message\":\"" + message + "\"}")
                    .build();
        } catch (Exception e) {
            log.error("Erro ao consumir mensagem: {}", e.getMessage(), e);
            return Response.status(Response.Status.INTERNAL_SERVER_ERROR)
                    .entity("{\"status\":\"error\",\"message\":\"" + e.getMessage() + "\"}")
                    .build();
        }
    }

    @GET
    @Path("/count")
    @Produces(MediaType.APPLICATION_JSON)
    public Response getMessageCount() {
        try {
            int count = consumer.getMessageCount();
            return Response.ok(Map.of("count", count)).build();
        } catch (Exception e) {
            return Response.status(Response.Status.INTERNAL_SERVER_ERROR)
                    .entity(Map.of("error", "Erro ao obter contagem de mensagens: " + e.getMessage()))
                    .build();
        }
    }
    
    @GET
    @Path("/consumed-count")
    @Produces(MediaType.APPLICATION_JSON)
    public Response getConsumedCount() {
        try {
            int count = consumer.getConsumedCount();
            return Response.ok(Map.of("consumed_count", count)).build();
        } catch (Exception e) {
            return Response.status(Response.Status.INTERNAL_SERVER_ERROR)
                    .entity(Map.of("error", "Erro ao obter contagem de mensagens consumidas: " + e.getMessage()))
                    .build();
        }
    }
}