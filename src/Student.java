import java.util.ArrayList;

public class Student {
    private static ArrayList<Integer> ids = new ArrayList<>();
    private String name;
    private int id;
    private Order order;

    Student(String name, int id){
        setName(name);
        setId(id);
    }

    void setName(String name){
        if(name == null || (!name.matches(".*[a-zA-Z].*")) ){
            throw new IllegalArgumentException();
        }
        else{
            this.name = name.trim();
        }
    }

    void setId(int id){
        if ((ids.contains(id)) || (id < 1000000 || id > 9999999)){
            throw new IllegalArgumentException();
        }
        else {
            if(this.id != 0){
                ids.remove(Integer.valueOf(this.id));
            }
            this.id = id;
            ids.add(id);
        }
    }

    void setOrder(Base base, ArrayList<AddOn> addOns, Pickup pickup){
        this.order = new Order(base, addOns, pickup);
    }

    String getName(){
        return this.name;
    }

    int getId(){
        return this.id;
    }

    Order getOrder(){
        return this.order;
    }
    void reset(){
        ids.remove(Integer.valueOf(this.id));
        this.id = 0;
        this.name = null;
        this.order = null;
    }

    void clearOrder(){
        this.order = null;
    }
}
