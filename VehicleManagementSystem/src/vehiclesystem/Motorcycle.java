package vehiclesystem;

public class Motorcycle extends Vehicle
{
    public boolean hasSidecar;
    public Motorcycle(String Brand,String Model,int Year,boolean hasSidecar) {
        super(Brand,Model,Year);
        this.hasSidecar = hasSidecar;
    }
    
    public boolean gethasSidecar() {
        return hasSidecar;
    }
    public void sethasSidecar(boolean hasSidecar) {
        this.hasSidecar = hasSidecar;
    }
    
    @Override
    public String startEngine() {
        return "Push button";
    }
    
    public void displayInfo() {
        super.displayInfo();
        System.out.println("Start Engine: "+startEngine());
        System.out.println("Has side Car: "+hasSidecar);
    }

}
