package src.service.interfaces;

public interface ShareService {


    public void persistShare(String shareId, Double price);

    public void buyShare(String clientId,String shareId,Integer units,Integer day);

    public void sellShare(String clientId, String shareId, Integer units, Integer day);
}
