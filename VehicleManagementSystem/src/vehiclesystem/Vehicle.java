package vehiclesystem;

public abstract class Vehicle{
    
    public String Brand;
    public String Model;
    public int Year;
    
    //constructor
    
    public Vehicle(String Brand, String Model, int Year) {
        this.Brand = Brand;
        this.Model = Model;
        this.Year = Year;
    }
    
    //getters and setters
    public String getBrand() {
        return Brand;
    }
    public void setBrand(String Brand) {
        this.Brand = Brand;
    }
    public String Model() {
        return Model;
    }
    public void setModel(String Model) {
        this.Model = Model;
    }
    public int getYear() {
        return Year;
    }
    public void setYear(int Year) {
        this.Year = Year;
    }
    
    public abstract String startEngine();
    
    public void displayInfo() {
        System.out.println("Brand: "+Brand);
        System.out.println("Model: "+Model);
        System.out.println("Year: "+Year);
    }
}