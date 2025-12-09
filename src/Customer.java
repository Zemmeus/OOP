public class Customer {
    private int id;
    private String name;
    private String IIN;

    public Customer(int id, String name, String IIN) {
        this.id = id;
        this.name = name;
        this.IIN = IIN;
    }


    // Getters and Setters

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void SetName(String name){
        this.name = name;
    }

    public void setIIN(String IIN) {
        this.IIN = IIN;
    }

    public String getIIN() {
        return IIN;
    }

    @Override
    public String toString(){
        return "Customer{" + "id=" + id + ", name=" + name + ", IIN=" + IIN + '}';
    }

}
