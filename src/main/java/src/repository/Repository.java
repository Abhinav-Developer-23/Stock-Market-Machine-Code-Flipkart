package src.repository;

import src.entities.Client;
import src.entities.Share;

import java.util.concurrent.ConcurrentHashMap;

public class Repository {


    public static ConcurrentHashMap<String, Client> clientDb=new ConcurrentHashMap<>();
    public static ConcurrentHashMap<String, Share> shareDb=new ConcurrentHashMap<>();
}
