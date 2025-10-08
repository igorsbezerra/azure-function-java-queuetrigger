package dev.igor;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.JsonMappingException;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.microsoft.azure.functions.ExecutionContext;
import com.microsoft.azure.functions.annotation.FunctionName;
import com.microsoft.azure.functions.annotation.QueueTrigger;

import dev.igor.models.Product;

public class FunctionQueue {
    @FunctionName("QueueProcessor")
    public void run(
            @QueueTrigger(
                name = "message",
                queueName = "queuetrigger",
                connection = "AzureWebJobsStorage")
                String message,
            final ExecutionContext context) throws JsonMappingException, JsonProcessingException {
        context.getLogger().info("Java Queue trigger function processed a message: " + message);
        ObjectMapper mapper = new ObjectMapper();
        Product product = mapper.readValue(message, Product.class);
        context.getLogger().info("Deserialized Product: " + product.toString());
    }
}
