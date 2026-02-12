package Validators;

import model.Project;

public class DuplicateIndividuals {
    public static void validateDuplicateIndividual(Project project, String name)
            throws Exception {

        for (int i = 0; i < project.getIndividuals().size(); i++) {
            if (project.getIndividuals().get(i).equalsIgnoreCase(name)) {
                throw new Exception(
                        "Individual '" + name + "' already exists in this project.");
            }
        }
    }
}
