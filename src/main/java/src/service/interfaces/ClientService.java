package src.service.interfaces;

import src.constants.ClientType;

public interface ClientService {


    public void createClient(String clientId, double initialCapital, ClientType clientType);
    public void printAllClientsHoldings();
    public void printAllClientsHoldingsForParticularClient(String clientId);
}
