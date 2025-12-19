import java.util.*;

public class MAIN {
    public static void main(String[] args) throws InterruptedException {
        int FLOORS = 10;
        int ELEVATORS = 3;

        List<ELEVATOR> elevators = new ArrayList<>();

        for (int i = 0; i < ELEVATORS; i++) {
            ELEVATOR lift = new ELEVATOR(i + 1);
            elevators.add(lift);
            new Thread(lift).start();
        }

        DISPATCHER dispatcher = new DISPATCHER(elevators);
        Thread dispatcherThread = new Thread(dispatcher);
        dispatcherThread.start();

        Random random = new Random();

        for (int i = 0; i < 7; i++) {
            int from = 1 + random.nextInt(FLOORS);
            int to = 1 + random.nextInt(FLOORS);
            if (from == to) to = (to % FLOORS) + 1;

            dispatcher.addRequest(new PASSENGERREQUEST(from, to));
            Thread.sleep(2000);
        }

        System.out.println("\nВсе запросы отправлены");
        
        Thread.sleep(30000);
        
        System.out.println("\nОстанавливаем систему...");
        
        for (ELEVATOR elevator : elevators) {
            elevator.stopElevator();
        }
        
        Thread.sleep(3000);
        
        dispatcherThread.interrupt();
        
        System.out.println("Программа завершена.");
    }
}