import java.time.LocalTime;
import java.time.LocalDate;
import java.util.Scanner;
import java.util.ArrayList;
import java.io.*;
public class Main {
    public static void main(String[] args) throws IOException {
        
        Scanner scanner = new Scanner(System.in);
        int choice;
        String loadchoice;
        ArrayList<Task> taskList =  new ArrayList<>();
        System.out.println("Welcome to the Task scheduler");
        System.out.println("Would you like to load a task list (y/n):");
        System.out.print(">");
        loadchoice = scanner.nextLine();
        if ("y".equals(loadchoice)) {
            loadTasks(taskList);
        }

        do {
            System.out.println();
            System.out.println("What would you like to do:");
            System.out.println("1. add task");
            System.out.println("2. view task");
            System.out.println("3. view all tasks");
            System.out.println("4. mark task complete");
            System.out.println("5. delete task");
            System.out.println("6. exit");

            System.out.print("please choose one: ");

            choice = scanner.nextInt();
            scanner.nextLine();

            String nameinput;
            String dateinput;
            String timeinput;
            String saveinput;
            System.out.println();
            switch (choice) {
                case 1: {
                    System.out.println("Please input the name of the task");
                    System.out.print(">");
                    nameinput = scanner.nextLine();
                    System.out.println("Please input the date (YYYY-MM-DD)");
                    System.out.print(">");
                    dateinput = scanner.nextLine();
                    var dateformat = LocalDate.parse(dateinput);
                    System.out.println("Please input the time (HH:MM military time)");
                    System.out.print(">");
                    timeinput = scanner.nextLine();
                    var timeformat = LocalTime.parse(timeinput);
                    Task taskcreate = new Task(nameinput, dateformat, timeformat);
                    taskList.add(taskcreate);
                    System.out.println("Task added");
                    break;
                }
                case 2: {
                    var index = selectTask(taskList, scanner);
                    if (index == -1) {
                        break;
                    }
                    // System.out.println("Here is the task you selected:");
                    System.out.println(taskList.get(index).getTaskInfo());
                    break;
                }
                case 3: {
                    if (taskList.isEmpty()) {
                        System.out.println("There are no tasks");
                    } else {
                        for (Task t : taskList) {
                            System.out.println(t.getTaskInfo());
                        }
                    }
                    break;
                }
                case 4: {
                    var index = selectTask(taskList, scanner);
                    if (index == -1) {
                        break;
                    }
                    taskList.get(index).markComplete();
                    System.out.println("Task marked complete");
                    break;
                }
                case 5: {
                    var index = selectTask(taskList, scanner);
                    if (index == -1) {
                        break;
                    }
                    taskList.remove(index);
                    System.out.println("Task deleted");
                    break;
                }
                case 6: {
                    System.out.println("Would you like to save your task list (y/n):");
                    System.out.print(">");
                    saveinput = scanner.nextLine();
                    if ("y".equals(saveinput)) {
                        saveTasks(taskList);
                    }
                    System.out.println("goodbye");
                    break;
                }
                default: {
                    System.out.println("Invalid choice, please try again");
                }
            }
        } while (choice != 6);
        scanner.close();
    }

    public static int selectTask(ArrayList<Task> taskList, Scanner scanner) {
        if (taskList.isEmpty()) {
            System.out.println("There are no tasks");
            return -1;
        }
        for (int i = 0; i < taskList.size(); i++) {
            System.out.println((i + 1) + ". " + taskList.get(i).getTaskInfo());
        }
        System.out.print("Select a task number: ");
        int selection = scanner.nextInt();
        scanner.nextLine();

        int index = selection - 1;

        if (index < 0 || index >= taskList.size()) {
            System.out.println("Invalid selection.");
            return -1;
        }
        return index;
    }
    
    public static void saveTasks(ArrayList<Task> taskList) throws IOException {
        PrintWriter writer = new PrintWriter("tasks.txt");

        for (Task t : taskList) {
            writer.println(t.getName() + "|" + t.getDate() + "|" + t.getTime() + "|" + t.isCompleted());
        }

        writer.close();
            
        System.err.println("Tasks saved");
    }
    
    public static void loadTasks(ArrayList<Task> taskList) throws IOException {
        File file = new File("tasks.txt");

        if (!file.exists()) {
            System.out.println("No saved task file found.");
            return;
        }

        Scanner fileScanner = new Scanner(file);

        while (fileScanner.hasNextLine()) {
            String line = fileScanner.nextLine();
            String[] parts = line.split("\\|");

            String name = parts[0];
            LocalDate date = LocalDate.parse(parts[1]);
            LocalTime time = LocalTime.parse(parts[2]);
            boolean completed = Boolean.parseBoolean(parts[3]);

            Task task = new Task(name, date, time);

            if (completed) {
                task.markComplete();
            }

            taskList.add(task);
        }

        fileScanner.close();
            
        System.out.println("Tasks Loaded");
        System.out.println();
    }
}