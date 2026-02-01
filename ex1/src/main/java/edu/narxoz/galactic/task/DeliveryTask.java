package edu.narxoz.galactic.task;

import edu.narxoz.galactic.bodies.CelestialBody;
import edu.narxoz.galactic.cargo.Cargo;
import edu.narxoz.galactic.drones.Drone;

public class DeliveryTask {
    private CelestialBody origin;
    private CelestialBody destination;
    private Cargo cargo;
    private TaskState state;
    private Drone assignedDrone;

    public DeliveryTask(CelestialBody origin, CelestialBody destination, Cargo cargo){
        if (origin == null || destination == null || cargo == null) {
            throw new IllegalArgumentException("Origin, destination and cargo must not be null");
        }
        if (cargo.getWeightKg() <= 0) {
            throw new IllegalArgumentException("Cargo weight must be positive");
        }
        this.origin = origin;
        this.destination = destination;
        this.cargo = cargo;
        this.state = TaskState.CREATED;
        this.assignedDrone = null;
    }

    public Drone getAssignedDrone() {
        return assignedDrone;
    }

    public TaskState getState() {
        return state;
    }

    public Cargo getCargo() {
        return cargo;
    }

    public double getPayloadKg() {
        return cargo.getWeightKg();
    }

    public CelestialBody getDestination() {
        return destination;
    }

    public CelestialBody getOrigin() {
        return origin;
    }

    public double estimateTime(){
        if (assignedDrone == null) {
            throw new IllegalStateException("No drone assigned to task");
        }
        return origin.distanceTo(destination) / assignedDrone.speedKmPerMin();
    }

    public void setState(TaskState state){
        this.state = state;
    }

    public void setAssignedDrone(Drone drone){
        if (drone == null) {
            throw new IllegalArgumentException("Drone cannot be null");
        }
        this.assignedDrone = drone;
    }
}
