interface GasolineEngine {
    void refuel();
}

interface ElectricMotor {
    void recharge();
}

class HybridCar implements GasolineEngine, ElectricMotor {

    public void refuel() {
        System.out.println("Refueling petrol");
    }

    public void recharge() {
        System.out.println("Recharging battery");
    }
}

public class Main {
    public static void main(String[] args) {
        HybridCar car = new HybridCar();
        car.refuel();
        car.recharge();
    }
}