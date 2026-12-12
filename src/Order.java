import java.util.ArrayList;

public class Order {
    private Base base;
    private ArrayList<AddOn> addOns = new ArrayList<>();
    private Pickup pickup;

    Order(Base base, ArrayList<AddOn> addOns, Pickup pickup){
        setOrder(base, addOns, pickup);
    }

    void setOrder(Base base, ArrayList<AddOn> addOns, Pickup pickup){
        this.base = base;
        if(!(addOns == null)){
            this.addOns  = new ArrayList<>(addOns);
        }
        this.pickup = pickup;
    }
}
