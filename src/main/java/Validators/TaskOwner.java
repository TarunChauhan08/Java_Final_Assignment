package Validators;

import Exceptions.TaskOwnerException;
import model.Project;

public class TaskOwner {
    public static void validateTaskOwner(Project project, String owner)
            throws TaskOwnerException {
        boolean found = false;
        for (int i = 0; i < project.getIndividuals().size(); i++) {
            if (project.getIndividuals().get(i).equalsIgnoreCase(owner)) {
                found = true;
                break;
            }
        }
        if (!found) {
            throw new TaskOwnerException(
                    "Owner '" + owner + "' is not enrolled in this project.");
        }
    }
}
