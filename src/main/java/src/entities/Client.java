package src.entities;

import src.constants.ClientType;

import java.util.List;
import java.util.concurrent.ConcurrentHashMap;

public class Client {

    String clientId;
    Double capital;


    //key is shareId
    ConcurrentHashMap <String, List<Transaction>> transactionsMap;

    //key is shareId
    ConcurrentHashMap<String, Integer> holdingsMap;

    ClientType clientType;

    Double overDraftUsed;

    public String getClientId() {
        return clientId;
    }

    public void setClientId(String clientId) {
        this.clientId = clientId;
    }

    public Double getCapital() {
        return capital;
    }

    public void setCapital(Double capital) {
        this.capital = capital;
    }

    public ConcurrentHashMap<String, List<Transaction>> getTransactionsMap() {
        return transactionsMap;
    }

    public void setTransactionsMap(ConcurrentHashMap<String, List<Transaction>> transactionsMap) {
        this.transactionsMap = transactionsMap;
    }

    public ConcurrentHashMap<String, Integer> getHoldingsMap() {
        return holdingsMap;
    }

    public void setHoldingsMap(ConcurrentHashMap<String, Integer> holdingsMap) {
        this.holdingsMap = holdingsMap;
    }

    public ClientType getClientType() {
        return clientType;
    }

    public void setClientType(ClientType clientType) {
        this.clientType = clientType;
    }

    public Double getOverDraftUsed() {
        return overDraftUsed;
    }

    public void setOverDraftUsed(Double overDraftUsed) {
        this.overDraftUsed = overDraftUsed;
    }

    public Client(String clientId, Double capital, ConcurrentHashMap<String, List<Transaction>> transactionsMap, ConcurrentHashMap<String, Integer> holdingsMap, ClientType clientType, Double overDraftUsed) {
        this.clientId = clientId;
        this.capital = capital;
        this.transactionsMap = transactionsMap;
        this.holdingsMap = holdingsMap;
        this.clientType = clientType;
        this.overDraftUsed = overDraftUsed;
    }

    public static class ClientBuilder {
        private String clientId;
        private Double capital;
        private ConcurrentHashMap<String, List<Transaction>> transactionsMap;
        private ConcurrentHashMap<String, Integer> holdingsMap;
        private ClientType clientType;
        private Double overDraftUsed;

        public ClientBuilder setClientId(String clientId) {
            this.clientId = clientId;
            return this;
        }

        public ClientBuilder setCapital(Double capital) {
            this.capital = capital;
            return this;
        }

        public ClientBuilder setTransactionsMap(ConcurrentHashMap<String, List<Transaction>> transactionsMap) {
            this.transactionsMap = transactionsMap;
            return this;
        }

        public ClientBuilder setHoldingsMap(ConcurrentHashMap<String, Integer> holdingsMap) {
            this.holdingsMap = holdingsMap;
            return this;
        }

        public ClientBuilder setClientType(ClientType clientType) {
            this.clientType = clientType;
            return this;
        }

        public ClientBuilder setOverDraftUsed(Double overDraftUsed) {
            this.overDraftUsed = overDraftUsed;
            return this;
        }

        public Client createClient() {
            return new Client(clientId, capital, transactionsMap, holdingsMap, clientType, overDraftUsed);
        }
    }

    @Override
    public String toString() {
        return "Client{" +
                "clientId='" + clientId + '\'' +
                ", capital=" + capital +
                ", transactionsMap=" + transactionsMap +
                ", holdingsMap=" + holdingsMap +
                ", clientType=" + clientType +
                ", overDraftUsed=" + overDraftUsed +
                '}';
    }
}
