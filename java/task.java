import java.time.LocalDate;
import java.time.format.DateTimeParseException;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.Scanner;

public class task {

    enum Priority {
        LOW, MEDIUM, HIGH
    }

    static class TaskItem {
        private final int id;
        private String title;
        private String description;
        private Priority priority;
        private LocalDate dueDate;
        private boolean completed;

        TaskItem(int id, String title, String description, Priority priority, LocalDate dueDate) {
            this.id = id;
            this.title = title;
            this.description = description;
            this.priority = priority;
            this.dueDate = dueDate;
            this.completed = false;
        }

        int getId() {
            return id;
        }

        String getTitle() {
            return title;
        }

        void setTitle(String title) {
            this.title = title;
        }

        String getDescription() {
            return description;
        }

        void setDescription(String description) {
            this.description = description;
        }

        Priority getPriority() {
            return priority;
        }

        void setPriority(Priority priority) {
            this.priority = priority;
        }

        LocalDate getDueDate() {
            return dueDate;
        }

        void setDueDate(LocalDate dueDate) {
            this.dueDate = dueDate;
        }

        boolean isCompleted() {
            return completed;
        }

        void setCompleted(boolean completed) {
            this.completed = completed;
        }

        @Override
        public String toString() {
            String status = completed ? "[x]" : "[ ]";
            String due = (dueDate != null) ? " | Due: " + dueDate : "";
            String desc = (description != null && !description.isEmpty()) ? "\n      " + description : "";
            return String.format("%s #%d [%s] %s%s%s", status, id, priority, title, due, desc);
        }
    }

    private final List<TaskItem> tasks = new ArrayList<>();
    private final Scanner scanner = new Scanner(System.in);
    private int nextId = 1;

    public static void main(String[] args) {
        new task().run();
    }

    public void run() {
        System.out.println("=== Task Manager ===");
        boolean running = true;
        while (running) {
            printMenu();
            String choice = scanner.nextLine().trim();
            switch (choice) {
                case "1" -> addTask();
                case "2" -> listTasks(tasks, "All Tasks");
                case "3" -> listFilteredTasks();
                case "4" -> toggleTaskCompletion();
                case "5" -> editTask();
                case "6" -> deleteTask();
                case "7" -> searchTasks();
                case "8" -> clearCompleted();
                case "0" -> {
                    running = false;
                    System.out.println("Goodbye!");
                }
                default -> System.out.println("Invalid option. Please try again.");
            }
        }
    }

    private void printMenu() {
        long completedCount = tasks.stream().filter(TaskItem::isCompleted).count();
        long pendingCount = tasks.size() - completedCount;
        System.out.printf("%n--- Menu (Total: %d | Pending: %d | Done: %d) ---%n",
                tasks.size(), pendingCount, completedCount);
        System.out.println("1. Add task");
        System.out.println("2. List all tasks");
        System.out.println("3. Filter tasks (pending / completed / priority)");
        System.out.println("4. Toggle task completion");
        System.out.println("5. Edit task");
        System.out.println("6. Delete task");
        System.out.println("7. Search tasks");
        System.out.println("8. Clear completed tasks");
        System.out.println("0. Exit");
        System.out.print("Choose an option: ");
    }

    private void addTask() {
        String title = promptNonEmpty("Title: ");
        System.out.print("Description (optional): ");
        String description = scanner.nextLine().trim();
        Priority priority = promptPriority(Priority.MEDIUM);
        LocalDate dueDate = promptDueDate(null);

        TaskItem item = new TaskItem(nextId++, title, description, priority, dueDate);
        tasks.add(item);
        System.out.println("Added: " + item);
    }

    private void listTasks(List<TaskItem> list, String heading) {
        System.out.println("\n--- " + heading + " ---");
        if (list.isEmpty()) {
            System.out.println("No tasks found.");
            return;
        }
        list.stream()
                .sorted(Comparator.comparing(TaskItem::isCompleted)
                        .thenComparing(TaskItem::getPriority, Comparator.reverseOrder())
                        .thenComparingInt(TaskItem::getId))
                .forEach(System.out::println);
    }

    private void listFilteredTasks() {
        System.out.println("Filter by: 1) Pending  2) Completed  3) Priority");
        System.out.print("Choice: ");
        String choice = scanner.nextLine().trim();
        switch (choice) {
            case "1" -> {
                List<TaskItem> pending = tasks.stream().filter(t -> !t.isCompleted()).toList();
                listTasks(pending, "Pending Tasks");
            }
            case "2" -> {
                List<TaskItem> done = tasks.stream().filter(TaskItem::isCompleted).toList();
                listTasks(done, "Completed Tasks");
            }
            case "3" -> {
                Priority priority = promptPriority(Priority.MEDIUM);
                List<TaskItem> byPriority = tasks.stream()
                        .filter(t -> t.getPriority() == priority)
                        .toList();
                listTasks(byPriority, priority + " Priority Tasks");
            }
            default -> System.out.println("Invalid filter choice.");
        }
    }

    private void toggleTaskCompletion() {
        TaskItem item = findTaskByPrompt("Enter task ID to toggle: ");
        if (item == null) {
            return;
        }
        item.setCompleted(!item.isCompleted());
        System.out.println("Updated: " + item);
    }

    private void editTask() {
        TaskItem item = findTaskByPrompt("Enter task ID to edit: ");
        if (item == null) {
            return;
        }
        System.out.println("Leave input blank to keep current value.");

        System.out.print("Title [" + item.getTitle() + "]: ");
        String title = scanner.nextLine().trim();
        if (!title.isEmpty()) {
            item.setTitle(title);
        }

        System.out.print("Description [" + item.getDescription() + "]: ");
        String desc = scanner.nextLine().trim();
        if (!desc.isEmpty()) {
            item.setDescription(desc);
        }

        item.setPriority(promptPriority(item.getPriority()));
        item.setDueDate(promptDueDate(item.getDueDate()));
        System.out.println("Updated: " + item);
    }

    private void deleteTask() {
        TaskItem item = findTaskByPrompt("Enter task ID to delete: ");
        if (item == null) {
            return;
        }
        tasks.remove(item);
        System.out.println("Deleted task #" + item.getId() + ".");
    }

    private void searchTasks() {
        String query = promptNonEmpty("Search keyword: ").toLowerCase();
        List<TaskItem> matches = tasks.stream()
                .filter(t -> t.getTitle().toLowerCase().contains(query)
                        || t.getDescription().toLowerCase().contains(query))
                .toList();
        listTasks(matches, "Search Results for \"" + query + "\"");
    }

    private void clearCompleted() {
        int before = tasks.size();
        tasks.removeIf(TaskItem::isCompleted);
        int removed = before - tasks.size();
        System.out.println("Removed " + removed + " completed task(s).");
    }

    private TaskItem findTaskByPrompt(String prompt) {
        if (tasks.isEmpty()) {
            System.out.println("No tasks available.");
            return null;
        }
        System.out.print(prompt);
        String raw = scanner.nextLine().trim();
        int id;
        try {
            id = Integer.parseInt(raw);
        } catch (NumberFormatException e) {
            System.out.println("Invalid task ID.");
            return null;
        }
        for (TaskItem item : tasks) {
            if (item.getId() == id) {
                return item;
            }
        }
        System.out.println("Task #" + id + " not found.");
        return null;
    }

    private String promptNonEmpty(String prompt) {
        while (true) {
            System.out.print(prompt);
            String input = scanner.nextLine().trim();
            if (!input.isEmpty()) {
                return input;
            }
            System.out.println("Value cannot be empty.");
        }
    }

    private Priority promptPriority(Priority defaultPriority) {
        while (true) {
            System.out.print("Priority (LOW, MEDIUM, HIGH) [" + defaultPriority + "]: ");
            String raw = scanner.nextLine().trim().toUpperCase();
            if (raw.isEmpty()) {
                return defaultPriority;
            }
            try {
                return Priority.valueOf(raw);
            } catch (IllegalArgumentException e) {
                System.out.println("Invalid priority. Enter LOW, MEDIUM, or HIGH.");
            }
        }
    }

    private LocalDate promptDueDate(LocalDate defaultDate) {
        String current = (defaultDate != null) ? defaultDate.toString() : "none";
        while (true) {
            System.out.print("Due date (YYYY-MM-DD, or 'clear') [" + current + "]: ");
            String raw = scanner.nextLine().trim();
            if (raw.isEmpty()) {
                return defaultDate;
            }
            if (raw.equalsIgnoreCase("clear")) {
                return null;
            }
            try {
                return LocalDate.parse(raw);
            } catch (DateTimeParseException e) {
                System.out.println("Invalid date format. Use YYYY-MM-DD.");
            }
        }
    }
}
