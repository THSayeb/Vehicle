interface VehicleInterface {
    void accelerate();
    void brake();
    void changeGear(int gear);
    int getCurrentSpeed();
    int getCurrentGear();
}

class Vehicle implements VehicleInterface {
    private int speed;
    private int currentGear;
    private boolean isBrakeApplied;
    
    public Vehicle() {
        this.speed = 0;
        this.currentGear = 1;
        this.isBrakeApplied = false;
    }
    
    @Override
    public void accelerate() {
        if (!isBrakeApplied) {
            speed += (10 * currentGear);
            System.out.println("Accelerating... Speed increased by " + (10 * currentGear) + " km/h");
        } else {
            System.out.println("Cannot accelerate while brake is applied!");
        }
    }
    
    @Override
    public void brake() {
        isBrakeApplied = true;
        speed = Math.max(0, speed - 20);
        System.out.println("Brake applied! Speed reduced by 20 km/h");
    }
    
    @Override
    public void changeGear(int gear) {
        if (gear >= 1 && gear <= 5) {
            currentGear = gear;
            System.out.println("Gear changed to: " + gear);
        } else {
            System.out.println("Invalid gear! Please use gears 1-5");
        }
    }
    
    @Override
    public int getCurrentSpeed() {
        return speed;
    }
    
    @Override
    public int getCurrentGear() {
        return currentGear;
    }
    
    
    public void releaseBrake() {
        isBrakeApplied = false;
        System.out.println("Brake released");
    }
    
    public void displayStatus() {
        System.out.println("\n=== Vehicle Status ===");
        System.out.println("Current Speed: " + speed + " km/h");
        System.out.println("Current Gear: " + currentGear);
        System.out.println("Brake Status: " + (isBrakeApplied ? "Applied" : "Released"));
        System.out.println("=====================\n");
    }
}

public class Main {
    public static void main(String[] args) {
        Vehicle car = new Vehicle();
        
        System.out.println("Starting Vehicle Simulation...\n");
        
        car.displayStatus();
        
        car.accelerate();
        car.displayStatus();
        
        car.changeGear(2);
        car.accelerate();
        car.displayStatus();
        
        car.changeGear(3);
        car.accelerate();
        car.displayStatus();
        
        car.brake();
        car.displayStatus();
        
        car.accelerate();
        
        car.releaseBrake();
        car.accelerate();
        car.displayStatus();
        
        car.changeGear(4);
        car.accelerate();
        car.displayStatus();
        
        System.out.println("Applying brakes multiple times...");
        car.brake();
        car.brake();
        car.brake();
        car.displayStatus();
    }
}