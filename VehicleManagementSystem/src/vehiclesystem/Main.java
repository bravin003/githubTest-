package vehiclesystem;

public class Main
{

    public static void main(String[] args)
    {
        System.out.println(" ");
        System.out.println("======= Car Details==========");
       Car car = new Car("Mercedes","c200",2012,5);
       car.displayInfo();
       car.startEngine();
       
       System.out.println(" ");
       System.out.println("======= Motorcycle Details==========");
       Motorcycle c = new Motorcycle("Honda","cbr1000",2004,false);
       c.displayInfo();
       c.startEngine();
       
       System.out.println(" ");
       System.out.println("======= Updated Details==========");
       
       car.setnumDoors(3);
       car.displayInfo();
       c.sethasSidecar(true);
       c.displayInfo();
       
       Vehicle [] details = {car,c};
       for(Vehicle d : details) {
           d.startEngine();
       }
    }

}
