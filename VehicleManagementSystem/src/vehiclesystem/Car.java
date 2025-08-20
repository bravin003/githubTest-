package vehiclesystem;

public class Car extends Vehicle{
    public int numDoors;
    public Car(String Brand,String Model,int Year,int numDoors) {
        super(Brand,Model,Year);
        this.numDoors = numDoors;
    }
    public int getnumDoors() {
        return numDoors;
    }
    public void setnumDoors(int numDoors) {
        this.numDoors = numDoors;
    }
    
    @Override
    public String startEngine() {
        return "Turn key to startengine";
    }
    
    @Override
    public void displayInfo() {
        super.displayInfo();
        System.out.println("startEngine: " +startEngine());
        System.out.println("numDoors: "+numDoors);
    }
}