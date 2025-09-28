package src;

import src.constants.ClientType;
import src.service.ClientServiceImpl;
import src.service.ShareServiceImpl;
import src.service.interfaces.ClientService;
import src.service.interfaces.ShareService;

public class FlipStockBrokerDriver {

    public static FlipStockBrokerDriver instance=null;

    ClientService clientService=new ClientServiceImpl();

    ShareService shareService=new ShareServiceImpl();


    //singleton pattern
    private FlipStockBrokerDriver(){

    }
    public static synchronized FlipStockBrokerDriver getInsance()
    {
        if(instance==null)
        {
            instance=new FlipStockBrokerDriver();
        }

        return instance;

    }


    public void driveCode()
    {

        clientService.createClient("A",10000, ClientType.SILVER);
        shareService.persistShare("AAPL",10D);

        shareService.buyShare("A","AAPL",5,1);
        clientService.printAllClientsHoldings();
        clientService.printAllClientsHoldingsForParticularClient("A");

        shareService.sellShare("A","AAPL",5,1);
        clientService.printAllClientsHoldingsForParticularClient("A");


    }


    public static void main(String[] args) {

        FlipStockBrokerDriver flipStockBrokerDriver=new FlipStockBrokerDriver();
        flipStockBrokerDriver.driveCode();

    }
}
