package Functionalities;

import java.util.*;

import model.Program;
import model.Project;

public class PendingTasksByProejct {
    public static int pendingTasksByProject(List<Program> programs,
                                            String projectName) {

        int count = 0;

        for (int i = 0; i < programs.size(); i++) {
            for (int j = 0; j < programs.get(i).getProjects().size(); j++) {
                Project pr = programs.get(i).getProjects().get(j);

                if (pr.getName().equalsIgnoreCase(projectName)) {

                    for (int k = 0; k < pr.getTasks().size(); k++) {
                        if (pr.getTasks().get(k)
                                .getStatus()
                                .equalsIgnoreCase("PENDING")) {
                            count++;
                        }
                    }
                }
            }
        }
        return count;
    }

}
