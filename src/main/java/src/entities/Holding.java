package src.entities;

public class Holding {

    Integer sharesCount;
    String shareId;

    public Integer getSharesCount() {
        return sharesCount;
    }

    public void setSharesCount(Integer sharesCount) {
        this.sharesCount = sharesCount;
    }

    public String getShareId() {
        return shareId;
    }

    public void setShareId(String shareId) {
        this.shareId = shareId;
    }

    public Holding(Integer sharesCount, String shareId) {
        this.sharesCount = sharesCount;
        this.shareId = shareId;
    }
}
