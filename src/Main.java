/**import views.SimpleView;
import controllers.SimpleController;

public class Main {
    public static void main(String[] args) {
        SimpleView view = new SimpleView();
        SimpleController controller = new SimpleController(view);

        view.setVisible(true);
    }
}*/

import javax.swing.SwingUtilities;
import views.TestNetworkView;

public class Main {
    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            new TestNetworkView().setVisible(true);
        });
    }
}