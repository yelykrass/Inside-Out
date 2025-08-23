package dev.yely.views;

import dev.yely.controllers.MomentController;
import dev.yely.dtos.MomentRequestDTO;
import dev.yely.models.Emotion;
import dev.yely.singletons.MomentControllerSingleton;

public class MomentFormPostView extends View {

    private static MomentController CONTROLLER = MomentControllerSingleton.getInstance();

    public static void printStoreMenu() {

        String titleText = "Enter the title:";
        String momentDate = "Enter the date (dd/mm/year): ";
        String descriptionText = "Enter the description: ";

        System.out.print(titleText);
        String title = SCANNER.next();

        System.out.print(momentDate);
        String date = SCANNER.next();

        System.out.print(descriptionText);
        String description = SCANNER.next();

        Emotion emotion = EmotionListView.printEmotionList();

        MomentRequestDTO momentDTO = new MomentRequestDTO(title, date, description, emotion);
        CONTROLLER.StoreMoment(momentDTO);
        System.out.println("\nMoment lived added correctly.\n");

    }

}
