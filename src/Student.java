import java.util.ArrayList;

public class Student {
    static ArrayList<Integer> ids = new ArrayList<>();
    private String name;
    private int id;

    Student(String name, int id){
        setName(name);
        setId(id);
    }

    void setName(String name){
        if(!name.matches(".*[a-zA-z].*")){
            throw new IllegalArgumentException();
        }
        else{
            this.name = name;
        }
    }

    void setId(int id){
        if ((ids.contains(id)) || (id < 1000000 || id > 9999999)){
            throw new IllegalArgumentException();
        }
        else {
            if(this.id != 0){
                ids.remove(this.id);
            }
            this.id = id;
            ids.add(id);
        }
    }
}
