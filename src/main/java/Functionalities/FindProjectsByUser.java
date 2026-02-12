package Functionalities;
import model.Program;
import model.Project;
import java.util.ArrayList;
import java.util.List;
public class FindProjectsByUser {
    public static List<String> findProjectsByUser(List<Program> programs, String user) {
        List<String> result = new ArrayList<>();
        for (int i = 0; i < programs.size(); i++) {
            for (int j = 0; j < programs.get(i).getProjects().size(); j++) {
                Project pr = programs.get(i).getProjects().get(j);
                for (int k = 0; k < pr.getIndividuals().size(); k++) {
                    if (pr.getIndividuals().get(k).equalsIgnoreCase(user)) {
                        result.add(pr.getName());
                        break;
                    }
                }
            }
        }
        return result;
    }

}
