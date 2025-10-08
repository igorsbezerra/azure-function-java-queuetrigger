package dev.igor.models;

public class TableProduct {
    private String partitionKey;
    private String rowKey;
    private String description;

    public TableProduct() {
    }

    public TableProduct(String partitionKey, String rowKey, String description) {
        this.partitionKey = partitionKey;
        this.rowKey = rowKey;
        this.description = description;
    }

    public String getPartitionKey() {
        return partitionKey;
    }

    public void setPartitionKey(String partitionKey) {
        this.partitionKey = partitionKey;
    }

    public String getRowKey() {
        return rowKey;
    }

    public void setRowKey(String rowKey) {
        this.rowKey = rowKey;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

}
