
// TO DO LIST APP
	import java.util.ArrayList;
	import java.util.Scanner;

	class Task {
	    private String description;
	    private boolean isCompleted;

	    public Task(String description) {
	        this.description = description;
	        this.isCompleted = false;
	    }

	    public String getDescription() {
	        return description;
	    }

	    public boolean isCompleted() {
	        return isCompleted;
	    }

	    public void markAsComplete() {
	        this.isCompleted = true;
	    }

	    @Override
	    public String toString() {
	        return (isCompleted ? "[✓] " : "[ ] ") + description;
	    }
	}

	public class ToDoListApp {
	    static ArrayList<Task> taskList = new ArrayList<>();
	    static Scanner scanner = new Scanner(System.in);

	    public static void main(String[] args) {
	        int choice;

	        do {
	            displayMenu();
	            choice = getUserChoice();

	            switch (choice) {
	                case 1:
	                    addTask();
	                    break;
	                case 2:
	                    deleteTask();
	                    break;
	                case 3:
	                    markTaskComplete();
	                    break;
	                case 4:
	                    displayTasks();
	                    break;
	                case 5:
	                    System.out.println("Exiting application. Goodbye!");
	                    break;
	                default:
	                    System.out.println("Invalid choice. Try again.");
	            }

	        } while (choice != 5);

	        scanner.close();
	    }

	    // Method to show the menu
	    public static void displayMenu() {
	        System.out.println("\n--- TO-DO LIST MENU ---");
	        System.out.println("1. Add Task");
	        System.out.println("2. Delete Task");
	        System.out.println("3. Mark Task as Complete");
	        System.out.println("4. Display Tasks");
	        System.out.println("5. Exit");
	        System.out.print("Enter your choice: ");
	    }

	    // Method to get validated user choice
	    public static int getUserChoice() {
	        while (!scanner.hasNextInt()) {
	            System.out.print("Please enter a valid number: ");
	            scanner.next();
	        }
	        return scanner.nextInt();
	    }

	    // Method to add a task
	    public static void addTask() {
	        scanner.nextLine(); // consume newline
	        System.out.print("Enter task description: ");
	        String description = scanner.nextLine();
	        taskList.add(new Task(description));
	        System.out.println("Task added successfully.");
	    }

	    // Method to delete a task
	    public static void deleteTask() {
	        displayTasks();
	        if (taskList.isEmpty()) return;

	        System.out.print("Enter task number to delete: ");
	        int index = scanner.nextInt();
	        if (index >= 1 && index <= taskList.size()) {
	            taskList.remove(index - 1);
	            System.out.println("Task deleted successfully.");
	        } else {
	            System.out.println("Invalid task number.");
	        }
	    }

	    // Method to mark task as complete
	    public static void markTaskComplete() {
	        displayTasks();
	        if (taskList.isEmpty()) return;

	        System.out.print("Enter task number to mark as complete: ");
	        int index = scanner.nextInt();
	        if (index >= 1 && index <= taskList.size()) {
	            taskList.get(index - 1).markAsComplete();
	            System.out.println("Task marked as complete.");
	        } else {
	            System.out.println("Invalid task number.");
	        }
	    }

	    // Method to display tasks
	    public static void displayTasks() {
	        if (taskList.isEmpty()) {
	            System.out.println("No tasks in the list.");
	            return;
	        }

	        System.out.println("\n--- TO-DO LIST ---");
	        for (int i = 0; i < taskList.size(); i++) {
	            System.out.println((i + 1) + ". " + taskList.get(i));
	        }
	    }
	}



