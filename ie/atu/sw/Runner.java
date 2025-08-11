package ie.atu.sw;

public class Runner {

    public static void main(String[] args) {
        try {
            Menu menu = new Menu();
            menu.showMainMenu();
        } catch (Exception e) {
            System.out.println("An unexpected error occurred: " + e.getMessage());
            e.printStackTrace();
        }
    }
}
