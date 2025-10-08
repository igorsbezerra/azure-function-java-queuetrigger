package dev.igor;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.JsonMappingException;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.microsoft.azure.functions.ExecutionContext;
import com.microsoft.azure.functions.annotation.FunctionName;
import com.microsoft.azure.functions.annotation.QueueTrigger;
import com.microsoft.azure.functions.annotation.TableOutput;

import dev.igor.models.Product;
import dev.igor.models.TableProduct;

public class FunctionQueue {
    @FunctionName("QueueProcessor")
    @TableOutput(name = "tableOutput", tableName = "Products", connection = "AzureWebJobsStorage")
    public TableProduct run(@QueueTrigger(name = "message", queueName = "queuetrigger", connection = "AzureWebJobsStorage") String message,
                           final ExecutionContext context) throws JsonMappingException, JsonProcessingException {
        context.getLogger().info("Java Queue trigger function processed a message: " + message);
        ObjectMapper mapper = new ObjectMapper();
        Product product = mapper.readValue(message, Product.class);
        context.getLogger().info("Deserialized Product: " + product.toString());
        
        TableProduct tableProduct = new TableProduct(product.getCategory(), product.getId(), product.getDescription());
        context.getLogger().info("Sending product to Table Storage: PartitionKey=" + tableProduct.getPartitionKey() + 
                                ", RowKey=" + tableProduct.getRowKey());

        return tableProduct;
    }
}
