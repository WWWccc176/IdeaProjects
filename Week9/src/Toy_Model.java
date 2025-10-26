public class Toy_Model {
    //fields
    private final String name;
    private final int Price;
    private final int remainingUsingTime;
    private final int MAX_USETIME;

    //constructor
    public Toy_Model(String name, int price, int remainingUsingTime, int MAX_USETIME) {
        this.name = name;
        ValidatePrice(Price);
        this.Price = Price;
        this.remainingUsingTime = remainingUsingTime;

        this.MAX_USETIME = MAX_USETIME;
    }
}
