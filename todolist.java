package mini_project;

import java.util.Scanner;


public class todolist {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        String[] tasks = new String[10];
        int count = 0;
        int choice;
        
        do {
            System.out.println("\n===== TO DO LIST =====");
            System.out.println("1. Add Task");
            System.out.println("2. Update Task");
            System.out.println("3. Delete Task");
            System.out.println("4. View Tasks");
            System.out.println("5. Exit");

            System.out.print("Enter your choice: ");
            choice = sc.nextInt();
            sc.nextLine();

            switch(choice) {
                case 1:
                    System.out.print("Enter task: ");
                    tasks[count] = sc.nextLine();
                    count++;
                    break;
                case 2:
                    System.out.print("Enter task Number: ");
                    int update = sc.nextInt();
                    sc.nextLine();

                    System.out.println("Enter new task:");
                    tasks[update-1] = sc.nextLine();

                    System.out.println("Task updated successfully");
                    break;

                case 3:
                    System.out.print("Enter task Number: ");
                    int delete = sc.nextInt();
                    for (int i = delete - 1; i < count - 1; i++) {
                        tasks[i] = tasks[i + 1];
                        
                    }  
                    count--;
                    System.out.println("Task deleted successfully");
                    break;
                case 4:
                    System.out.println("\nTasks List:");
                    for (int i = 0; i < count; i++) {
                        System.out.println((i + 1) + ". " + tasks[i]);

                    }
                    break;
                case 5:
                    System.out.println("Thank You!");
                    break;
                default:
                    System.out.println("Invalid choice");

                
            }


        } while (choice != 5);
        sc.close();

    }
    
}
