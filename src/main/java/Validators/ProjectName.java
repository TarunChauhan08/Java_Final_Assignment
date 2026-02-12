package Validators;

import model.Program;

public class ProjectName {
    public static void validateProjectName(Program program, String name)
            throws Exception {
        for (int i = 0; i < program.getProjects().size(); i++) {
            if (program.getProjects().get(i).getName().equalsIgnoreCase(name)) {
                throw new Exception(
                        "Project '" + name + "' already exists in this program.");
            }
        }
    }
}
