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
    
    Base getBase(){
        return this.base;
    }
    
    ArrayList<AddOn> getAddOns(){
        return this.addOns;
    }
    
    Pickup getPickup(){
        return this.pickup;
    }

    String showAddOns(ArrayList<AddOn> input){
        String output = "";
        for(int i = 0; i < input.size(); i++){
            output += input.get(i).toString() + ((i < input.size() - 1)? "\n        " : "");
        }
        if(input.size() == 0){
            output = "none";
        }
        return output;
    }
}
