package src.service;

import src.constants.ClientType;
import src.entities.Client;
import src.service.interfaces.ClientService;

import java.util.concurrent.ConcurrentHashMap;

import static src.repository.Repository.clientDb;

public class ClientServiceImpl implements ClientService {


    @Override
    public void createClient(String clientId, double initialCapital, ClientType clientType) {

        try {
            Client client=new Client.ClientBuilder().setClientId(clientId).setClientType(clientType).
                    setCapital(initialCapital).setTransactionsMap(new ConcurrentHashMap<>()).setHoldingsMap(new ConcurrentHashMap<>()).setOverDraftUsed(0D).createClient();

            clientDb.put(clientId,client);

            System.out.printf("Successfully created client %s %n",clientId);
        } catch (Exception e) {

            System.out.printf("error while creating client;");
        }


    }

    public void printAllClientsHoldings()
    {

        for(var entry:clientDb.entrySet())
        {
            System.out.printf("holdings for client %s is %s and capital %s %n",entry.getKey(),entry.getValue().getHoldingsMap(),entry.getValue().getCapital());
        }

    }

    public void printAllClientsHoldingsForParticularClient(String clientId)
    {

        for(var entry:clientDb.entrySet())
        {
            if(!entry.getKey().equals(clientId))
            {
                continue;
            }
            System.out.printf("holdings for client %s is %s and capital %s %n",entry.getKey(),entry.getValue().getHoldingsMap(),entry.getValue().getCapital());
        }

    }


}
