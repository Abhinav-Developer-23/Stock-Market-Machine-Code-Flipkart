package src.entities;

public class Transaction {


    Integer day;
    Integer units;


    public Integer getDay() {
        return day;
    }

    public void setDay(Integer day) {
        this.day = day;
    }

    public Integer getUnits() {
        return units;
    }

    public void setUnits(Integer units) {
        this.units = units;
    }

    public Transaction(Integer day, Integer units) {
        this.day = day;
        this.units = units;
    }
}
