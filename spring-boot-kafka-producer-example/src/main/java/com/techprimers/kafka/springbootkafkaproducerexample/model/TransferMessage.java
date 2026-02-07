package com.techprimers.kafka.springbootkafkaproducerexample.model;

public class TransferMessage{

    String eventId;     // UUID
    String eventType;    // "TransferSucceeded", ...
    String transferId;
    String accountId;    // dùng cho ledger topic
    long occurredAtEpochMs;
    String payload;

    public TransferMessage(String eventId, String eventType, String transferId, String accountId, long occurredAtEpochMs, String payload) {
        this.eventId = eventId;
        this.eventType = eventType;
        this.transferId = transferId;
        this.accountId = accountId;
        this.occurredAtEpochMs = occurredAtEpochMs;
        this.payload = payload;
    }

    public String getEventId() {
        return eventId;
    }

    public void setEventId(String eventId) {
        this.eventId = eventId;
    }

    public String getEventType() {
        return eventType;
    }

    public void setEventType(String eventType) {
        this.eventType = eventType;
    }

    public String getTransferId() {
        return transferId;
    }

    public void setTransferId(String transferId) {
        this.transferId = transferId;
    }

    public String getAccountId() {
        return accountId;
    }

    public void setAccountId(String accountId) {
        this.accountId = accountId;
    }

    public long getOccurredAtEpochMs() {
        return occurredAtEpochMs;
    }

    public void setOccurredAtEpochMs(long occurredAtEpochMs) {
        this.occurredAtEpochMs = occurredAtEpochMs;
    }

    public String getPayload() {
        return payload;
    }

    public void setPayload(String payload) {
        this.payload = payload;
    }

    @Override
    public String toString() {
        return "TransferMessage{" +
                "eventId='" + eventId + '\'' +
                ", eventType='" + eventType + '\'' +
                ", transferId='" + transferId + '\'' +
                ", accountId='" + accountId + '\'' +
                ", occurredAtEpochMs=" + occurredAtEpochMs +
                ", payload=" + payload +
                '}';
    }
}

