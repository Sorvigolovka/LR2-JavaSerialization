package model;

public class Reader {
    private String name;
    private int cardNumber;

    public Reader() {}

    public Reader(String name, int cardNumber) {
        this.name = name;
        this.cardNumber = cardNumber;
    }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }
    public int getCardNumber() { return cardNumber; }
    public void setCardNumber(int cardNumber) { this.cardNumber = cardNumber; }

    @Override
    public String toString() {
        return name + " (квиток #" + cardNumber + ")";
    }
}
