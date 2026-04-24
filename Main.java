interface Engine {
    void updateSpeed(int carSpeed);
}

class GasolineEngine implements Engine {
    @Override
    public void updateSpeed(int carSpeed) {
        System.out.println("Gas Engine running at car speed: " + carSpeed);
    }
}

class ElectronicEngine implements Engine {
    @Override
    public void updateSpeed(int carSpeed) {
        System.out.println("Electric Engine running at car speed: " + carSpeed);
    }
}

class MixedHybridEngine implements Engine {
    private GasolineEngine gasEngine = new GasolineEngine();
    private ElectronicEngine electricEngine = new ElectronicEngine();

    @Override
    public void updateSpeed(int carSpeed) {
        if (carSpeed < 50) {
            System.out.println("Hybrid: Using Electric Engine");
            electricEngine.updateSpeed(carSpeed);
        } else {
            System.out.println("Hybrid: Using Gas Engine");
            gasEngine.updateSpeed(carSpeed);
        }
    }
}

class Car {
    private Engine engine;
    private int speed = 0;

    public Car(Engine engine) {
        this.engine = engine;
    }

    public void setEngine(Engine engine) {
        this.engine = engine;
    }

    public void start() {
        speed = 0;
        System.out.println("Car started at speed 0");
        engine.updateSpeed(speed);
    }

    public void stop() {
        if (speed == 0) {
            System.out.println("Car stopped");
        } else {
            System.out.println("Stop failed: speed must be 0 first");
        }
    }

    public void accelerate() {
        if (speed < 200) {
            speed += 20;
            System.out.println("Car speed: " + speed);
            engine.updateSpeed(speed);
        }
    }

    public void brake() {
        if (speed > 0) {
            speed -= 20;
            if (speed < 0) speed = 0;
            System.out.println("Car speed: " + speed);
            engine.updateSpeed(speed);
        }
    }
}

class CarFactory {

    public static Car createCar(String engineType) {
        Engine engine = createEngine(engineType);
        return new Car(engine);
    }

    public static void changeEngine(Car car, String engineType) {
        car.setEngine(createEngine(engineType));
    }

    private static Engine createEngine(String type) {
        switch (type) {
            case "gas":
                return new GasolineEngine();
            case "electric":
                return new ElectronicEngine();
            case "hybrid":
                return new MixedHybridEngine();
            default:
                throw new IllegalArgumentException("Invalid engine type");
        }
    }
}

public class Main {
    public static void main(String[] args) {

        Car car = CarFactory.createCar("gas");

        car.start();
        car.accelerate();
        car.accelerate();
        car.brake();
        car.brake();
        car.stop();

        System.out.println("---- Change to Hybrid ----");

        CarFactory.changeEngine(car, "hybrid");

        car.start();
        car.accelerate();
        car.accelerate();
        car.accelerate();
        car.brake();
        car.stop();
    }
}
