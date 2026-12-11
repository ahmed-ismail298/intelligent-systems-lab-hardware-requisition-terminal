import java.util.ArrayList;

public class Order {
    Base base;
    ArrayList<AddOn> addOns = new ArrayList<>();
    Pickup pickup;

    Order(Base base, ArrayList<AddOn> addOns, Pickup pickup){
        this.base = base;
        if(!(addOns == null)){
            this.addOns = addOns;
        }
        this.pickup = pickup;
    }
}
