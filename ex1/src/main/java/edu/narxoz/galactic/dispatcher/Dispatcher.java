package edu.narxoz.galactic.dispatcher;

import edu.narxoz.galactic.drones.Drone;
import edu.narxoz.galactic.drones.DroneStatus;
import edu.narxoz.galactic.task.DeliveryTask;
import edu.narxoz.galactic.task.TaskState;

public class Dispatcher {
    public Result assignTask(DeliveryTask task, Drone drone){
        if (task == null || drone == null){
            return new Result(false,"Task or Drone is null");
        }
        if (drone.getStatus() != DroneStatus.IDLE){
            return new Result(false,"Drone is not IDLE");
        }
        if (task.getPayloadKg() >= drone.getMaxPayloadKg()){
            return new Result(false,"Too heavy");
        }
        if (task.getState() != TaskState.CREATED){
            return new Result(false,"task is not created");
        }
        task.setState(TaskState.ASSIGNED);
        task.setAssignedDrone(drone);
        drone.setStatus(DroneStatus.IN_FLIGHT);

        return new Result(true,"ok");
    }
    public Result completeTask(DeliveryTask task){
        if(task == null){
            return new Result(false,"task is null");
        }
        if (task.getState() != TaskState.ASSIGNED){
            return new Result(false,"Task is not assigned");
        }
        Drone drone = task.getAssignedDrone();
        if (drone == null){
            return new Result(false,"drone is not assigned");
        }
        if (drone.getStatus() != DroneStatus.IN_FLIGHT){
            return new Result(false,"drone is in flight");
        }

        task.setState(TaskState.DONE);
        drone.setStatus(DroneStatus.IDLE);

        return new Result(true,"ok");
    }
}
