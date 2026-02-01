package edu.narxoz.galactic.drones;

public abstract class Drone {
    private String id;
    private DroneStatus status;
    private double maxPayloadKg;

    protected Drone(String id, double maxPayloadKg){
        if (maxPayloadKg <= 0 )
            throw new IllegalArgumentException("Invalid parametrs");
        this.id = id;
        this.maxPayloadKg = maxPayloadKg;
        this.status = DroneStatus.IDLE;
    }

    public void setStatus(DroneStatus status) {
        this.status = status;
    }

    public double getMaxPayloadKg() {
        return maxPayloadKg;
    }

    public DroneStatus getStatus() {
        return status;
    }

    public String getId() {
        return id;
    }

   public abstract double speedKmPerMin();
}


