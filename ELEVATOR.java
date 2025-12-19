import java.util.concurrent.*;

class ELEVATOR implements Runnable {
    private final int id;
    private int currentFloor = 1;
    private boolean active = true;

    private PASSENGERREQUEST.DIRECTION direction = PASSENGERREQUEST.DIRECTION.UP;

    private final ConcurrentLinkedQueue<Integer> targets = new ConcurrentLinkedQueue<>();

    public ELEVATOR(int id) {
        this.id = id;
    }

    public int getId() { 
        return id; 
    }

    public synchronized int getCurrentFloor() { 
        return currentFloor; 
    }

    public synchronized PASSENGERREQUEST.DIRECTION getDirection() { 
        return direction; 
    }

    public synchronized boolean isEmpty() {
        return targets.isEmpty();
    }

    public synchronized void addTarget(int floor) {
        System.out.println("[Dispatcher] Лифт " + id + " получил цель: этаж " + floor);
        targets.add(floor);
    }

    private void openDoors() {
        System.out.println("[Elevator " + id + "] Двери открываются на этаже " + currentFloor);
        sleep(700);
    }

    private void closeDoors() {
        System.out.println("[Elevator " + id + "] Двери закрываются");
        sleep(700);
    }

    private void moveOneFloor() {
        if (direction == PASSENGERREQUEST.DIRECTION.UP)
            currentFloor++;
        else
            currentFloor--;

        System.out.println("[Elevator " + id + "] Проехал на этаж " + currentFloor);
        sleep(500);
    }

    private void chooseDirection(int target) {
        direction = (target > currentFloor)
                ? PASSENGERREQUEST.DIRECTION.UP
                : PASSENGERREQUEST.DIRECTION.DOWN;
    }

    private void processTargets() {
        Integer target = targets.peek();
        if (target == null) return;

        chooseDirection(target);

        if (currentFloor == target) {
            openDoors();
            System.out.println("[Elevator " + id + "] Прибыл на этаж " + target);
            targets.poll();
            closeDoors();
        } else {
            moveOneFloor();
        }
    }

    @Override
    public void run() {
        System.out.println("[Elevator " + id + "] Запуск лифта...");
        while (active) {
            processTargets();
            sleep(200);
        }
        System.out.println("[Elevator " + id + "] Остановлен");
    }

    public void stopElevator() {
        active = false;
    }

    private void sleep(long ms) {
        try { 
            Thread.sleep(ms); 
        } catch (InterruptedException ignored) {}
    }
}
