import java.util.*;
import java.util.concurrent.*;

class DISPATCHER implements Runnable {
    private final List<ELEVATOR> elevators;
    private final BlockingQueue<PASSENGERREQUEST> requests = new LinkedBlockingQueue<>();

    public DISPATCHER(List<ELEVATOR> elevators) {
        this.elevators = elevators;
    }

    public void addRequest(PASSENGERREQUEST request) {
        System.out.println("[System] Новый запрос: " + request);
        requests.add(request);
    }

    private ELEVATOR chooseElevator(PASSENGERREQUEST request) {
        ELEVATOR best = null;
        int bestScore = Integer.MAX_VALUE;
        
        for (ELEVATOR e : elevators) {
            int score = getElevatorScore(e, request);
            if (score < bestScore) {
                bestScore = score;
                best = e;
            }
        }
        
        if (best != null) {
            System.out.println("[Dispatcher] Назначен лифт " + best.getId() + 
                             " для " + request);
        }
        return best;
    }
    
    private int getElevatorScore(ELEVATOR elevator, PASSENGERREQUEST request) {
        int currentFloor = elevator.getCurrentFloor();
        int startFloor = request.getStartFloor();
        PASSENGERREQUEST.DIRECTION elevatorDirection = elevator.getDirection();
        PASSENGERREQUEST.DIRECTION requestDirection = request.getDirection();
        
        int distance = Math.abs(currentFloor - startFloor);
        int score = distance * 10;
        
        if (elevator.isEmpty()) {
            score -= 200;
            return score;
        }
        
        if (elevatorDirection == requestDirection) {
            if (elevatorDirection == PASSENGERREQUEST.DIRECTION.UP && currentFloor <= startFloor) {
                score -= 100;
            } else if (elevatorDirection == PASSENGERREQUEST.DIRECTION.DOWN && currentFloor >= startFloor) {
                score -= 100;
            }
        } else {
            score += 50;
        }
        
        return score;
    }

    @Override
    public void run() {
        System.out.println("[Dispatcher] Запуск диспетчера...");
        while (true) {
            try {
                PASSENGERREQUEST request = requests.take();
                ELEVATOR e = chooseElevator(request);
                if (e != null) {
                    e.addTarget(request.getStartFloor());
                    e.addTarget(request.getFinalFloor());
                }
            } catch (InterruptedException ignored) {}
        }
    }
}