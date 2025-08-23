package dev.yely.views;

import dev.yely.controllers.MomentController;
import dev.yely.dtos.MomentDTOInput;
import dev.yely.dtos.MomentDTOOutput;
import dev.yely.singletons.MomentControllerSingleton;

public class MomentFormPostView extends View {

    private static MomentController CONTROLLER = MomentControllerSingleton.getInstance();

    public static void printStoreMenu() {
        System.out.println("Ingrese el título:");
        String title = SCANNER.next();
        System.out.println("Ingresa la fecha (dd/mm/year):");
        String momentDate = SCANNER.next();
        System.out.println("Ingrese la descripción:");
        String description = SCANNER.next();

        MomentDTOInput dtoInput = new MomentDTOInput(title, momentDate, description);
        MomentDTOOutput dtoOutput = CONTROLLER.createMoment(dtoInput);
    }

}
