import model.Program;

import java.util.List;
import java.util.Scanner;

import static Functionalities.FindProgramByUser.findProgramsByUser;
import static Functionalities.FindProgramNameByProject.findProgramByProject;
import static Functionalities.FindProjectsByUser.findProjectsByUser;
import static Functionalities.PendingTasksByProejct.pendingTasksByProject;
import static Functionalities.PendingTaskyByUserAndProgram.pendingTasksByUserAndProgram;
import static Functionalities.TotalPendingTasksForUser.pendingTasksByUser;

public class TaskTrackingSystem {
    public static void runMenu(List<Program> programs, Scanner sc) {
        while (true) {

            System.out.println("\n====== TASK TRACKING SYSTEM ======");
            System.out.println("1. Find Programs by User");
            System.out.println("2. Find Projects by User");
            System.out.println("3. Total Pending Tasks for User");
            System.out.println("4. Pending Tasks for User in Program");
            System.out.println("5. Pending Tasks for Project");
            System.out.println("6. Find Program by Project");
            System.out.println("7. Exit");
            System.out.print("Choose option: ");
            int choice = Integer.parseInt(sc.nextLine());

            switch (choice) {

                case 1:
                    System.out.print("Enter user name: ");
                    String user1 = sc.nextLine();
                    System.out.println(findProgramsByUser(programs, user1));
                    break;

                case 2:
                    System.out.print("Enter user name: ");
                    String user2 = sc.nextLine();
                    System.out.println(findProjectsByUser(programs, user2));
                    break;

                case 3:
                    System.out.print("Enter user name: ");
                    String user3 = sc.nextLine();
                    System.out.println("Pending Tasks: "
                            + pendingTasksByUser(programs, user3));
                    break;

                case 4:
                    System.out.print("Enter user name: ");
                    String user4 = sc.nextLine();
                    System.out.print("Enter program name: ");
                    String progName = sc.nextLine();
                    System.out.println("Pending Tasks: "
                            + pendingTasksByUserAndProgram(programs, user4, progName));
                    break;

                case 5:
                    System.out.print("Enter project name: ");
                    String projectName = sc.nextLine();
                    System.out.println("Pending Tasks: "
                            + pendingTasksByProject(programs, projectName));
                    break;

                case 6:
                    System.out.print("Enter project name: ");
                    String projName = sc.nextLine();
                    System.out.println("Program Name: "
                            + findProgramByProject(programs, projName));
                    break;

                case 7:
                    System.out.println("Exiting...");
                    return;

                default:
                    System.out.println("Invalid choice.");
            }
        }
    }
}
