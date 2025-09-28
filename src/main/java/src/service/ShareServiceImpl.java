package src.service;

import src.entities.Client;
import src.entities.Share;
import src.entities.Transaction;
import src.exceptions.InsufficientCapitalException;
import src.service.interfaces.ShareService;

import java.util.ArrayList;
import java.util.List;

import static src.repository.Repository.clientDb;
import static src.repository.Repository.shareDb;

public class ShareServiceImpl implements ShareService {


    // can be used to create/update
    @Override
    public void persistShare(String shareId, Double price) {

        try {

            Share share = shareDb.get(shareId);
            if (share == null) {
                share = new Share.ShareBuilder().setShareId(shareId).setPrice(price).createShare();
                shareDb.put(shareId, share);
            } else {
                share.setPrice(price);

            }
            System.out.printf("Share successfully created with id %s %n", shareId);
        } catch (Exception e) {

            System.out.println("error while creating share");
        }
    }

    public void buyShare(String clientId, String shareId, Integer units, Integer day) {
        try {
            Share share = shareDb.get(shareId);

            Client client = clientDb.get(clientId);
            //can add validations
            Double costPrice = share.getPrice() * units * 1.05;

            if (client.getCapital() < costPrice) {
                System.out.println("insufficient capital");
                throw new InsufficientCapitalException("Capital insufficient");
            }

            client.setCapital(client.getCapital() - costPrice);

            Transaction transaction = new Transaction(day, units);

            if (client.getTransactionsMap().get(shareId) == null) {
                client.getTransactionsMap().put(shareId, new ArrayList<>());
                client.getTransactionsMap().get(shareId).add(transaction);
            } else {
                client.getTransactionsMap().get(shareId).add(transaction);
            }

            if (client.getHoldingsMap().get(shareId) == null) {
                client.getHoldingsMap().put(shareId, units);
            } else {
                client.getHoldingsMap().put(shareId, client.getHoldingsMap().get(shareId) + units);
            }
            System.out.println("Successfully bought shares for client "+clientId);
        } catch (InsufficientCapitalException e) {
            System.out.println("error while buying shares");
        }


    }


    @Override
    public void sellShare(String clientId, String shareId, Integer units, Integer day) {

        try {
            Share share = shareDb.get(shareId);

            Client client = clientDb.get(clientId);

            List<Transaction> txnList=client.getTransactionsMap().get(shareId);

            Transaction txn=txnList.get(txnList.size()-1);

            Double price=0D;

            if(txn.getDay().equals(day))
            {

                price=share.getPrice()*units-share.getPrice()*units*0.1;


            }
            else
            {
                price=share.getPrice()*units-share.getPrice()*units*0.5;
            }

            client.setCapital(client.getCapital()+price);


            System.out.println("Successfully sold shares for client "+clientId);
        } catch (Exception e) {
            System.out.println("error while selling shares");
        }


    }


}
