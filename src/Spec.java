public abstract class Spec {
    private String name;
    private double price;

    Spec(String name, double price){
        setName(name);
        setPrice(price);
    }

    void setName(String name){
        this.name = name;
    }

    void setPrice(double price){
        this.price = price; 
    }

    String getName(){
        return this.name;
    }

    double getPrice(){
        return this.price;
    }

    @Override
    public String toString(){
        return this.getName() + "\u00A0$" + getPrice();
    }
}
