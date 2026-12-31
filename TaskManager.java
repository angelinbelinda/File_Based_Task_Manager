
import java.io.*;
import java.util.ArrayList;

public class TaskManager {

    private ArrayList<Task> tasks = new ArrayList<>();
    private final String FILE_NAME = "tasks.txt";

    // Add a new task
    public void addTask(int id, String title)
            throws InvalidTaskException {

        if (title == null || title.trim().isEmpty()) {
            throw new InvalidTaskException("Task title cannot be empty!");
        }

        if (id <= 0) {
            throw new InvalidTaskException("Task ID must be positive!");
        }

        for (Task task : tasks) {
            if (task.getId() == id) {
                throw new InvalidTaskException("Task ID already exists!");
            }
        }

        tasks.add(new Task(id, title));
        saveTasks();
        System.out.println("Task added successfully!");
    }

    // Display all tasks
    public void listTasks() {

        if (tasks.isEmpty()) {
            System.out.println("No tasks available.");
            return;
        }

        for (Task task : tasks) {
            System.out.println(task);
        }
    }

    // Mark task as completed
    public void completeTask(int id) {

        for (Task task : tasks) {
            if (task.getId() == id) {
                task.markCompleted();
                saveTasks();
                System.out.println("Task completed!");
                return;
            }
        }

        System.out.println("Task not found!");
    }

    // Delete a task
    public void deleteTask(int id) {

        for (Task task : tasks) {
            if (task.getId() == id) {
                tasks.remove(task);
                saveTasks();
                System.out.println("Task deleted!");
                return;
            }
        }

        System.out.println("Task not found!");
    }

    // Save tasks to file
    public void saveTasks() {

        try (BufferedWriter writer =
                     new BufferedWriter(new FileWriter(FILE_NAME))) {

            for (Task task : tasks) {
                writer.write(task.toString());
                writer.newLine();
            }

        } catch (IOException e) {
            System.out.println("Error saving tasks: " + e.getMessage());
        }
    }

    // Load tasks from file
    public void loadTasks() {

        tasks.clear();

        File file = new File(FILE_NAME);

        if (!file.exists()) {
            System.out.println("Task file not found. Starting fresh.");
            return;
        }

        try (BufferedReader reader =
                     new BufferedReader(new FileReader(file))) {

            String line;

            while ((line = reader.readLine()) != null) {

                try {
                    String[] data = line.split(",", -1);

                    if (data.length != 3) {
                        throw new IllegalArgumentException();
                    }

                    int id = Integer.parseInt(data[0]);
                    String title = data[1];
                    boolean completed;

                    if (data[2].equals("true")) {
                        completed = true;
                    } else if (data[2].equals("false")) {
                        completed = false;
                    } else {
                        throw new IllegalArgumentException();
                    }

                    if (id <= 0 || title.trim().isEmpty()) {
                        throw new IllegalArgumentException();
                    }

                    boolean duplicate = false;

                    for (Task task : tasks) {
                        if (task.getId() == id) {
                            duplicate = true;
                            break;
                        }
                    }

                    if (duplicate) {
                        System.out.println("Skipping duplicate task: " + line);
                        continue;
                    }

                    Task task = new Task(id, title);

                    if (completed) {
                        task.markCompleted();
                    }

                    tasks.add(task);

                } catch (IllegalArgumentException e) {
                    System.out.println("Skipping damaged line: " + line);
                }
            }

            System.out.println("Tasks loaded successfully!");

        } catch (IOException e) {
            System.out.println("Error loading tasks: " + e.getMessage());
        }
    }
}
