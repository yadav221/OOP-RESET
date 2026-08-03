import uk.ac.leedsbeckett.oop.UserInterface;

public class RunRailwaySim {
    public static void main(String[] args) {
        javax.swing.SwingUtilities.invokeLater(() -> {
            UserInterface ui = new UserInterface();
            ui.setVisible(true);
        });
    }
}
