import Exceptions.DuplicateProgramException;
import Exceptions.TaskOwnerException;
import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import model.Program;
import model.Project;
import model.Root;
import model.Task;
import java.io.FileWriter;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;
import static Functionalities.FindProgramByUser.findProgramsByUser;
import static Functionalities.FindProgramNameByProject.findProgramByProject;
import static Functionalities.FindProjectsByUser.findProjectsByUser;
import static Functionalities.PendingTasksByProejct.pendingTasksByProject;
import static Functionalities.PendingTaskyByUserAndProgram.pendingTasksByUserAndProgram;
import static Functionalities.TotalPendingTasksForUser.pendingTasksByUser;
import static Validators.DuplicateIndividuals.validateDuplicateIndividual;
import static Validators.ProgramValidator.validateProgramName;
import static Validators.ProjectName.validateProjectName;
import static Validators.TaskOwner.validateTaskOwner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Root data = new Root();
        List<Program> programs = new ArrayList<>();
        data.setProgramA(programs);
        try {
            System.out.print("Enter number of programs: ");
            int programCount = Integer.parseInt(sc.nextLine());
            for (int i = 0; i < programCount; i++) {
                System.out.print("Enter program name: ");
                String programName = sc.nextLine();
                validateProgramName(programs, programName);
                Program program = new Program();
                program.setName(programName);
                program.setProjects(new ArrayList<>());
                programs.add(program);
                System.out.print("Enter number of projects in this program: ");
                int projectCount = Integer.parseInt(sc.nextLine());
                for (int j = 0; j < projectCount; j++) {
                    System.out.print("Enter project name: ");
                    String projectName = sc.nextLine();
                    validateProjectName(program, projectName);
                    Project project = new Project();
                    project.setName(projectName);
                    project.setIndividuals(new ArrayList<>());
                    project.setTasks(new ArrayList<>());
                    program.getProjects().add(project);
                    System.out.print("Enter number of individuals: ");
                    int individualCount = Integer.parseInt(sc.nextLine());
                    for (int k = 0; k < individualCount; k++) {
                        System.out.print("Enter individual name: ");
                        String individual = sc.nextLine();
                        validateDuplicateIndividual(project, individual);
                        project.getIndividuals().add(individual);
                    }
                    System.out.print("Enter number of tasks: ");
                    int taskCount = Integer.parseInt(sc.nextLine());
                    for (int t = 0; t < taskCount; t++) {
                        Task task = new Task();
                        System.out.print("Enter task title: ");
                        task.setTitle(sc.nextLine());
                        System.out.print("Enter task status (PENDING/COMPLETED): ");
                        task.setStatus(sc.nextLine());
                        System.out.print("Enter task owner: ");
                        String owner = sc.nextLine();
                        validateTaskOwner(project, owner);
                        task.setOwner(owner);
                        project.getTasks().add(task);
                    }
                }
            }
            Gson gson = new Gson();
            FileWriter writer = new FileWriter("output.json");
            writer.write(gson.toJson(data));
            writer.close();
            System.out.println("JSON file created successfully!");
            System.out.println("\nReading data from JSON...");
            String json = Files.readString(Path.of("output.json"));
            Root file =gson.fromJson(json, Root.class);
            List<Program> loadedPrograms = file.getProgramA();
            TaskTrackingSystem.runMenu(loadedPrograms, sc);
        } catch (Exception e) {
            System.out.println("Error: " + e.getMessage());
        }
    }
}
