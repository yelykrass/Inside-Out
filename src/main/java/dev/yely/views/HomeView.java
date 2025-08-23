package dev.yely.views;

public class HomeView extends View {

  public static void printMenu() {

    String mainMenu = """
        My diary:
               1. Add momentum
               2. See all available times
               3. Delete a moment
               4. Filter the moments
               5. Export to CSV
               6. Exit

               Select an option:
        """;

    System.out.println(mainMenu);

    int option = SCANNER.nextInt();

    if (option == 1)
      MomentFormPostView.printStoreMenu();
  }

}
