package Functionalities;

import model.Program;
import model.Project;

import java.util.*;

public class FindProgramByUser {
    public static List<String> findProgramsByUser(List<Program> programs, String user) {
        List<String> result = new ArrayList<>();
        for (int i = 0; i < programs.size(); i++) {
            Program p = programs.get(i);
            for (int j = 0; j < p.getProjects().size(); j++) {
                Project pr = p.getProjects().get(j);
                for (int k = 0; k < pr.getIndividuals().size(); k++) {
                    if (pr.getIndividuals().get(k).equalsIgnoreCase(user)) {
                        result.add(p.getName());
                        break;
                    }
                }
            }
        }
        return result;
    }

}
