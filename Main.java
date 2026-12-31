
import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);
        TaskManager manager = new TaskManager();

        manager.loadTasks();

        while (true) {

            System.out.println("\n===== FILE-BASED TASK MANAGER =====");
            System.out.println("1. Add Task");
            System.out.println("2. View Tasks");
            System.out.println("3. Complete Task");
            System.out.println("4. Delete Task");
            System.out.println("5. Exit");

            System.out.print("Enter your choice: ");

            try {
                int choice = Integer.parseInt(scanner.nextLine());

                switch (choice) {

                    case 1:
                        System.out.print("Enter Task ID: ");
                        int id = Integer.parseInt(scanner.nextLine());

                        System.out.print("Enter Task Title: ");
                        String title = scanner.nextLine();

                        manager.addTask(id, title);
                        break;

                    case 2:
                        System.out.println("\n--- TASK LIST ---");
                        manager.listTasks();
                        break;

                    case 3:
                        System.out.print("Enter Task ID to complete: ");
                        int completeId = Integer.parseInt(scanner.nextLine());

                        manager.completeTask(completeId);
                        break;

                    case 4:
                        System.out.print("Enter Task ID to delete: ");
                        int deleteId = Integer.parseInt(scanner.nextLine());

                        manager.deleteTask(deleteId);
                        break;

                    case 5:
                        System.out.println("Thank you for using Task Manager!");
                        scanner.close();
                        return;

                    default:
                        System.out.println("Invalid choice! Try again.");
                }

            } catch (NumberFormatException e) {
                System.out.println("Please enter a valid number!");
            } catch (InvalidTaskException e) {
                System.out.println("Error: " + e.getMessage());
            }
        }
    }
}
