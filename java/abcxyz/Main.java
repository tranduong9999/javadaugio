
interface IMixable {
    void mix();
}

abstract class Drink {
    protected String id;
    protected String name;
    protected double price;

    public Drink(String id, String name, double price) {
        this.id = id;
        this.name = name;
        this.price = price;
    }

    public abstract double calculatePrice();

    public void displayInfo() {
        System.out.println("Ma: " + id);
        System.out.println("Ten: " + name);
        System.out.println("Gia goc: " + price);
    }
}

class Coffee extends Drink {

    private final boolean hasMilk;

    public Coffee(String id, String name, double price, boolean hasMilk) {
        super(id, name, price);
        this.hasMilk = hasMilk;
    }

    @Override
    public double calculatePrice() {
        return hasMilk ? price + 5000 : price;
    }

    @Override
    public void displayInfo() {
        super.displayInfo();
        System.out.println(hasMilk ? "Co sua" : "Den da");
    }
}

class FruitJuice extends Drink implements IMixable {

    private final int discountPercent;

    public FruitJuice(String id, String name, double price, int discountPercent) {
        super(id, name, price);
        this.discountPercent = discountPercent;
    }

    @Override
    public double calculatePrice() {
        return price - (price * discountPercent / 100.0);
    }

    @Override
    public void mix() {
        System.out.println("Dang ep trai cay tuoi...");
    }
}

public class Main {

    public static void main(String[] args) {

        Drink[] drinks = new Drink[3];

        drinks[0] = new Coffee("CF01", "Bac siu", 30000, true);
        drinks[1] = new FruitJuice("FJ01", "Nuoc cam", 40000, 10);
        drinks[2] = null;

        for (Drink drink : drinks) {

            if (drink != null) {

                System.out.println("----- Hoa don -----");

                drink.displayInfo();
                System.out.println("Thanh tien: " + drink.calculatePrice());

                if (drink instanceof IMixable mixable) {
                    mixable.mix();
                }

                System.out.println();
            }
        }
    }
}