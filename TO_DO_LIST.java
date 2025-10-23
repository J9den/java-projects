import java.time.LocalDate;
import java.util.*;
// главный класс программы
public class TO_DO_LIST {
    public static void main(String[] args) {
        new TaskManager().startApplication();
    }
}
// модель одной задачи
class Task {
    private static int taskCounter = 1; // счетчик для уникальныч ID задач
    private final int taskId; // уникальный ID
    private String taskName; // название задачи
    private LocalDate deadline; // дата выполнения
    private String priorityLevel; // уровень приоритета
    
    public Task(String taskName, LocalDate deadline, String priorityLevel) {
        this.taskId = taskCounter++;
        this.taskName = taskName;
        this.deadline = deadline;
        this.priorityLevel = priorityLevel;
    }
    // геттеры и сеттеры
    public int getTaskId() { return taskId; }
    public String getTaskName() { return taskName; }
    public void setTaskName(String taskName) { this.taskName = taskName; }
    public LocalDate getDeadline() { return deadline; }
    public void setDeadline(LocalDate deadline) { this.deadline = deadline; }
    public String getPriorityLevel() { return priorityLevel; }
    public void setPriorityLevel(String priorityLevel) { this.priorityLevel = priorityLevel; }
    // вывод задачи в консоль
    @Override
    public String toString() {
        return String.format("#%d %s | Приоритет: %s | Срок: %s", 
                           taskId, taskName, priorityLevel, deadline);
    }
}
// основной менеджер для работы со списком задач
class TaskManager {
    private  final List<Task> taskList = new ArrayList<>(); // список для хранения задач
    private  final Scanner userInput = new Scanner(System.in); // чтение ввода пользователя
    // главный цикл - меню
    public void startApplication() {
        while (true) {
            displayMainMenu();
            String userChoice = userInput.nextLine();
            
            switch (userChoice) {
                case "1" -> displayAllTasks();
                case "2" -> createNewTask();
                case "3" -> modifyTask();
                case "4" -> removeTask();
                case "5" -> searchTasksByAttributes();
                case "0" -> { 
                    System.out.println("Выход из приложения...");
                    return; 
                }
                default -> System.out.println("Неверный выбор! Попробуйте снова.");
            }
        }
    }
    
    private void displayMainMenu() {
        System.out.println("\n=== TO-DO LIST ===");
        System.out.println("Выберите:");
        System.out.println("1. Показать все задачи");
        System.out.println("2. Добавить новую задачу");
        System.out.println("3. Редактировать задачу");
        System.out.println("4. Удалить задачу");
        System.out.println("5. Поиск задач");
        System.out.println("0. Выход");
        System.out.print("Ваш выбор: ");
    }
    // показ всех задач
    private void displayAllTasks() {
        if (taskList.isEmpty()) {
            System.out.println("Список задач пуст.");
            return;
        }
        // сортировка задач по времени
        taskList.sort(Comparator.comparing(Task::getDeadline));
        System.out.println("\n=== ВАШИ ЗАДАЧИ ===");
        for (Task currentTask : taskList) {
            System.out.println(currentTask);
        }
    }
    // добавление задачи
    private void createNewTask() {
        System.out.println("\n=== ДОБАВЛЕНИЕ НОВОЙ ЗАДАЧИ ===");
        
        String taskName = getValidTaskName();
        LocalDate taskDeadline = getValidDeadline();
        String taskPriority = getValidPriority();
        
        Task newTask = new Task(taskName, taskDeadline, taskPriority);
        taskList.add(newTask);
        
        System.out.println("Задача успешно добавлена! ID задачи: " + newTask.getTaskId());
    }
    
    // проверка названия задачи
    private String getValidTaskName() {
        while (true) {
            System.out.print("Введите название задачи: ");
            String name = userInput.nextLine().trim();
            
            if (!name.isEmpty()) {
                return name;
            } else {
                System.out.println("Ошибка: название задачи не может быть пустым!");
            }
        }
    }
    
    // проверка даты
    private LocalDate getValidDeadline() {
        while (true) {
            System.out.print("Введите срок выполнения (гггг-мм-дд): ");
            String dateInput = userInput.nextLine().trim();
            
            try {
                return LocalDate.parse(dateInput);
            } catch (Exception e) {
                System.out.println("Ошибка: неверный формат даты! Используйте гггг-мм-дд");
            }
        }
    }
    
    // проверка приоритета
    private String getValidPriority() {
        while (true) {
            System.out.print("Введите уровень приоритета (HIGH/MEDIUM/LOW): ");
            String priority = userInput.nextLine().trim().toUpperCase();
            
            if (priority.equals("HIGH") || priority.equals("MEDIUM") || priority.equals("LOW")) {
                return priority;
            } else {
                System.out.println("Ошибка: приоритет должен быть HIGH, MEDIUM или LOW!");
            }
        }
    }
    // редактирование задачи
    private void modifyTask() {
        if (taskList.isEmpty()) {
            System.out.println("Нет задач для редактирования.");
            return;
        }
        
        try {
            System.out.print("Введите ID задачи для редактирования: ");
            int targetTaskId = Integer.parseInt(userInput.nextLine());
            
            for (Task taskToEdit : taskList) {
                if (taskToEdit.getTaskId() == targetTaskId) {
                    System.out.println("Редактируем задачу: " + taskToEdit);
                    // изменение названия
                    System.out.print("Новое название (Enter - оставить без изменений): ");
                    String updatedTaskName = userInput.nextLine();
                    if (!updatedTaskName.isEmpty()) {
                        taskToEdit.setTaskName(updatedTaskName);
                    }
                    // изменение даты
                    System.out.print("Новая дата (гггг-мм-дд, Enter - оставить без изменений): ");
                    String newDateInput = userInput.nextLine();
                    if (!newDateInput.isEmpty()) {
                        try {
                            taskToEdit.setDeadline(LocalDate.parse(newDateInput));
                        } catch (Exception e) {
                            System.out.println("Ошибка: неверный формат даты! Дата не изменена.");
                        }
                    }
                    // изменение приоритета
                    System.out.print("Новый приоритет (HIGH/MEDIUM/LOW, Enter - оставить без изменений): ");
                    String newPriorityInput = userInput.nextLine();
                    if (!newPriorityInput.isEmpty()) {
                        String upperPriority = newPriorityInput.toUpperCase();
                        if (upperPriority.equals("HIGH") || upperPriority.equals("MEDIUM") || upperPriority.equals("LOW")) {
                            taskToEdit.setPriorityLevel(upperPriority);
                        } else {
                            System.out.println("Ошибка: приоритет должен быть HIGH, MEDIUM или LOW! Приоритет не изменен.");
                        }
                    }
                    
                    System.out.println("Задача успешно обновлена!");
                    return;
                }
            }
            System.out.println("Задача с ID " + targetTaskId + " не найдена.");
        } catch (NumberFormatException e) {
            System.out.println("Ошибка: ID должен быть числом!");
        }
    }
    
    // удаление задачи
    private void removeTask() {
        if (taskList.isEmpty()) {
            System.out.println("Нет задач для удаления.");
            return;
        }
        
        try {
            System.out.print("Введите ID задачи для удаления: ");
            int taskIdToRemove = Integer.parseInt(userInput.nextLine());
            
            boolean taskRemoved = taskList.removeIf(task -> task.getTaskId() == taskIdToRemove);
            
            if (taskRemoved) {
                System.out.println("Задача успешно удалена!");
            } else {
                System.out.println("Задача с указанным ID не найдена.");
            }
        } catch (NumberFormatException e) {
            System.out.println("Ошибка: ID должен быть числом!");
        }
    }
    // поиск по атрибутам
    private void searchTasksByAttributes() {
        if (taskList.isEmpty()) {
            System.out.println("Нет задач для поиска.");
            return;
        }
        // меню поиска
        System.out.println("\n=== ПОИСК ЗАДАЧ ===");
        System.out.println("1. Поиск по названию");
        System.out.println("2. Поиск по приоритету");
        System.out.println("3. Поиск по дате выполнения");
        System.out.print("Выберите тип поиска: ");
        
        String searchType = userInput.nextLine();
        
        switch (searchType) {
            case "1" -> searchByTaskName();
            case "2" -> searchByPriorityLevel();
            case "3" -> searchByDeadline();
            default -> System.out.println("Неверный выбор типа поиска.");
        }
    }
    // поиск по названию
    private void searchByTaskName() {
        System.out.print("Введите текст для поиска в названии задачи: ");
        String searchQuery = userInput.nextLine().toLowerCase();
        
        boolean tasksFound = false;
        System.out.println("\nРезультаты поиска по названию:");
        for (Task currentTask : taskList) {
            if (currentTask.getTaskName().toLowerCase().contains(searchQuery)) {
                System.out.println(currentTask);
                tasksFound = true;
            }
        }
        if (!tasksFound) {
            System.out.println("Задачи по вашему запросу не найдены.");
        }
    }
    // поиск по приоритету
    private void searchByPriorityLevel() {
        System.out.print("Введите приоритет для поиска (HIGH/MEDIUM/LOW): ");
        String targetPriority = userInput.nextLine().toUpperCase();
        
        if (!targetPriority.equals("HIGH") && !targetPriority.equals("MEDIUM") && !targetPriority.equals("LOW")) {
            System.out.println("Ошибка: приоритет должен быть HIGH, MEDIUM или LOW");
            return;
        }
        
        boolean tasksFound = false;
        System.out.println("\nРезультаты поиска по приоритету '" + targetPriority + "':");
        for (Task currentTask : taskList) {
            if (currentTask.getPriorityLevel().equals(targetPriority)) {
                System.out.println(currentTask);
                tasksFound = true;
            }
        }
        if (!tasksFound) {
            System.out.println("Задачи с указанным приоритетом не найдены.");
        }
    }
    // поиск по дате
    private void searchByDeadline() {
        System.out.print("Введите дату для поиска (гггг-мм-дд): ");
        try {
            LocalDate searchDate = LocalDate.parse(userInput.nextLine());
            
            boolean tasksFound = false;
            System.out.println("\nРезультаты поиска по дате " + searchDate + ":");
            for (Task currentTask : taskList) {
                if (currentTask.getDeadline().equals(searchDate)) {
                    System.out.println(currentTask);
                    tasksFound = true;
                }
            }
            if (!tasksFound) {
                System.out.println("Задачи на указанную дату не найдены.");
            }
        } catch (Exception e) {
            System.out.println("Ошибка: неверный формат даты! Используйте формат гггг-мм-дд");
        }
    }
}
