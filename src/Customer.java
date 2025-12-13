public class Customer {
    private int id;
    private String name;
    private String IIN;

    public Customer(int id, String name, String IIN) {
        setId(id);
        setName(name);
        setIIN(IIN);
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

    public void setName(String name){
        this.name = name;
    }

    public void setIIN(String IIN) {
        if (IIN.length() != 12) {throw new IllegalArgumentException("IIN must be 12 characters long");}
        this.IIN = IIN;
    }

    public String getIIN() {
        return IIN;
    }

    @Override
    public String toString(){
        return "Customer{" + "id=" + id + ", name=" + name + ", IIN=" + IIN + '}';
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) {return true;}
        if (obj == null) {return false;}
        if (getClass() != obj.getClass()) {return false;}

        Customer other = (Customer) obj;
        return id == other.id;
    }

    @Override
    public int hashCode() {
        return Integer.valueOf(id).hashCode();
    }

}
