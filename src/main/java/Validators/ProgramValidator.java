package Validators;

import Exceptions.DuplicateProgramException;
import model.Program;

import java.util.List;

public class ProgramValidator {
    public static void validateProgramName(List<Program> programs, String name)
            throws DuplicateProgramException {
        for (int i = 0; i < programs.size(); i++) {
            if (programs.get(i).getName().equalsIgnoreCase(name)) {
                throw new DuplicateProgramException(
                        "Program '" + name + "' already exists.");
            }
        }
    }
}
