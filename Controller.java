import javafx.event.EventHandler;
import javafx.event.ActionEvent;
import javafx.scene.control.Button;

public class Controller implements EventHandler<ActionEvent> {
  private Model model;

  public Controller(Viewer viewer) {
    model = new Model(viewer);
  };

  public void handle(ActionEvent event) {
    Button button = (Button)event.getSource();
    String nameButton = button.getText();
    model.doAction(nameButton);
  };
}
