package Functionalities;
import java.util.*;
import model.Program;
import model.Project;
import model.Task;
public class TotalPendingTasksForUser {
    public static int pendingTasksByUser(List<Program> programs, String user) {
        int count = 0;
        for (int i = 0; i < programs.size(); i++) {
            for (int j = 0; j < programs.get(i).getProjects().size(); j++) {
                Project pr = programs.get(i).getProjects().get(j);

                for (int k = 0; k < pr.getTasks().size(); k++) {
                    Task t = pr.getTasks().get(k);

                    if (t.getOwner().equalsIgnoreCase(user)
                            && t.getStatus().equalsIgnoreCase("PENDING")) {
                        count++;
                    }
                }
            }
        }
        return count;
    }

}
