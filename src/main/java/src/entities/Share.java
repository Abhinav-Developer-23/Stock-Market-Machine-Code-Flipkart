package src.entities;

public class Share {


    String shareId;
    Double price;

    public String getShareId() {
        return shareId;
    }

    public void setShareId(String shareId) {
        this.shareId = shareId;
    }

    public Double getPrice() {
        return price;
    }

    public void setPrice(Double price) {
        this.price = price;
    }

    public Share(String shareId, Double price) {
        this.shareId = shareId;
        this.price = price;
    }


    public static class ShareBuilder {
        private String shareId;
        private Double price;

        public ShareBuilder setShareId(String shareId) {
            this.shareId = shareId;
            return this;
        }

        public ShareBuilder setPrice(Double price) {
            this.price = price;
            return this;
        }

        public Share createShare() {
            return new Share(shareId, price);
        }
    }
}
