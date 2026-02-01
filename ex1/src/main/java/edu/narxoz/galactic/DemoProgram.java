package edu.narxoz.galactic;

import edu.narxoz.galactic.bodies.CelestialBody;
import edu.narxoz.galactic.cargo.Cargo;
import edu.narxoz.galactic.dispatcher.Dispatcher;
import edu.narxoz.galactic.dispatcher.Result;
import edu.narxoz.galactic.drones.Drone;
import edu.narxoz.galactic.drones.HeavyDrone;
import edu.narxoz.galactic.drones.LightDrone;
import edu.narxoz.galactic.task.DeliveryTask;

public class DemoProgram {
    public static void main(String[] args) {
        Dispatcher dispatcher = new Dispatcher();

        CelestialBody earth = new CelestialBody("Earth", 0, 0);
        CelestialBody mars = new CelestialBody("Mars", 3, 4);
        Cargo heavyCargo = new Cargo(100, "Ore");

        DeliveryTask task = new DeliveryTask(earth, mars, heavyCargo);

        Drone lightDrone = new LightDrone("L1", 50);
        Drone heavyDrone = new HeavyDrone("H1", 200);

        System.out.println("Assign LightDrone: " + dispatcher.assignTask(task, lightDrone));
        Result result = dispatcher.assignTask(task, heavyDrone);
        System.out.println("Assign HeavyDrone: " + result);
        System.out.println("Estimated time: " + task.estimateTime() + " minutes");
        Result completion = dispatcher.completeTask(task);
        System.out.println("Completion: " + completion);
        System.out.println("Final Drone Status: " + heavyDrone.getStatus());
        System.out.println("Final Task State: " + task.getState());
    }
}
