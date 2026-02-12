package Functionalities;

import model.Program;
import model.Project;

import java.util.*;

public class FindProgramNameByProject {
    public static String findProgramByProject(List<Program> programs,
                                              String projectName) {

        for (int i = 0; i < programs.size(); i++) {
            Program p = programs.get(i);

            for (int j = 0; j < p.getProjects().size(); j++) {
                if (p.getProjects().get(j)
                        .getName()
                        .equalsIgnoreCase(projectName)) {
                    return p.getName();
                }
            }
        }
        return null;
    }

}
