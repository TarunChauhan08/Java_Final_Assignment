package Functionalities;

import model.Program;
import model.Project;
import model.Task;

import java.util.*;

public class PendingTaskyByUserAndProgram {
    public static int pendingTasksByUserAndProgram(List<Program> programs,
                                                   String user,
                                                   String programName) {
        int count = 0;
        for (int i = 0; i < programs.size(); i++) {
            Program p = programs.get(i);
            if (p.getName().equalsIgnoreCase(programName)) {
                for (int j = 0; j < p.getProjects().size(); j++) {
                    Project pr = p.getProjects().get(j);
                    for (int k = 0; k < pr.getTasks().size(); k++) {
                        Task t = pr.getTasks().get(k);
                        if (t.getOwner().equalsIgnoreCase(user)
                                && t.getStatus().equalsIgnoreCase("PENDING")) {
                            count++;
                        }
                    }
                }
            }
        }
        return count;
    }

}
