package dev.yely.views;

import dev.yely.models.Emotion;

public class EmotionListView extends View {

    public static Emotion printEmotionList() {
        int orderNum = 1;

        System.out.println("Select an emotion:");

        for (Emotion emotion : Emotion.values()) {
            System.out.println(orderNum + ". " + emotion);
            orderNum++;
        }

        System.out.print("\nEnter your option: ");
        int option = SCANNER.nextInt();

        if (option < 1 || option > Emotion.values().length) {
            System.out.println("Number of emotion is wrong! Try again.");
            option = 0;
            printEmotionList();
        }

        Emotion emotion = Emotion.values()[option - 1];

        return emotion;
    }

}
