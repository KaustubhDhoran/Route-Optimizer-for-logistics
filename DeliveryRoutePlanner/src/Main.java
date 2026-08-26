public class Main {
    public static void main(String[] args) {
        // Initialize graph (auto-syncs to DB)
        Graph graph = new Graph();

        // Start terminal interface
        UserInterface ui = new UserInterface();
        ui.showMenu();
    }
}