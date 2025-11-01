import javafx.application.Application;
import javafx.stage.Stage;
import javafx.scene.Scene;
import javafx.scene.layout.VBox;
import javafx.scene.control.TextField;
import javafx.geometry.Insets;
import javafx.scene.layout.GridPane;
import javafx.geometry.Pos;
import javafx.scene.control.Button;
import javafx.scene.text.Font;
import javafx.scene.control.Label;


public class Viewer extends Application {
  private Controller controller;
  private TextField textField;

  public Viewer() {
    controller = new Controller(this);
  }

  public void start(Stage primaryStage) {
    GridPane grid = new GridPane();

    grid.setHgap(10);
    grid.setVgap(10);
    grid.setAlignment(Pos.CENTER);

    Font fontTextField = new Font("Bernard MT Condensed", 25);
    textField = new TextField();
    textField.setEditable(false);
    textField.setPrefHeight(50);
    textField.setAlignment(Pos.CENTER_RIGHT);
    textField.setFont(fontTextField);
    textField.setStyle("-fx-text-fill: red;");

    Font fontButton = new Font("Bernard MT Condensed", 25);

    Button buttonSeven = new Button("7");
    buttonSeven.setPrefSize(60, 60);
    buttonSeven.setFont(fontButton);
    buttonSeven.setStyle("-fx-text-fill: #333333;");
    buttonSeven.setOnAction(controller);

    Button buttonEight = new Button("8");
    buttonEight.setPrefSize(60, 60);
    buttonEight.setFont(fontButton);
    buttonEight.setStyle("-fx-text-fill: #333333;");
    buttonEight.setOnAction(controller);

    Button buttonNine = new Button("9");
    buttonNine.setPrefSize(60, 60);
    buttonNine.setFont(fontButton);
    buttonNine.setStyle("--fx-text-fill: #333333;");
    buttonNine.setOnAction(controller);

    Button buttonDivide = new Button("/");
    buttonDivide.setPrefSize(60, 60);
    buttonDivide.setFont(fontButton);
    buttonDivide.setStyle(
              "-fx-background-color: #3a4f7a;" +
              "-fx-text-fill: white;" +
              "-fx-font-size: 14px;" +
              "-fx-font-weight: bold;" +
              "-fx-border-radius: 6;" +
              "-fx-background-radius: 6;");
    buttonDivide.setOnAction(controller);

    Button buttonFour = new Button("4");
    buttonFour.setPrefSize(60, 60);
    buttonFour.setFont(fontButton);
    buttonFour.setStyle("-fx-text-fill: #333333;");
    buttonFour.setOnAction(controller);

    Button buttonFive = new Button("5");
    buttonFive.setPrefSize(60, 60);
    buttonFive.setFont(fontButton);
    buttonFive.setStyle("-fx-text-fill: #333333;");
    buttonFive.setOnAction(controller);

    Button buttonSix = new Button("6");
    buttonSix.setPrefSize(60, 60);
    buttonSix.setFont(fontButton);
    buttonSix.setStyle("-fx-text-fill: #333333;");
    buttonSix.setOnAction(controller);

    Button buttonMulti = new Button("*");
    buttonMulti.setPrefSize(60, 60);
    buttonMulti.setFont(fontButton);
    buttonMulti.setStyle(
              "-fx-background-color: #3a4f7a;" +
              "-fx-text-fill: white;" +
              "-fx-font-size: 14px;" +
              "-fx-font-weight: bold;" +
              "-fx-border-radius: 6;" +
              "-fx-background-radius: 6;");
    buttonMulti.setOnAction(controller);

    Button buttonOne = new Button("1");
    buttonOne.setPrefSize(60, 60);
    buttonOne.setFont(fontButton);
    buttonOne.setStyle("-fx-text-fill: #333333;");
    buttonOne.setOnAction(controller);

    Button buttonTwo = new Button("2");
    buttonTwo.setPrefSize(60, 60);
    buttonTwo.setFont(fontButton);
    buttonTwo.setStyle("-fx-text-fill: #333333;");
    buttonTwo.setOnAction(controller);

    Button buttonThree = new Button("3");
    buttonThree.setPrefSize(60, 60);
    buttonThree.setFont(fontButton);
    buttonThree.setStyle("-fx-text-fill: #333333;");
    buttonThree.setOnAction(controller);

    Button buttonMinus = new Button("-");
    buttonMinus.setPrefSize(60, 60);
    buttonMinus.setFont(fontButton);
    buttonMinus.setStyle(
              "-fx-background-color: #3a4f7a;" +
              "-fx-text-fill: white;" +
              "-fx-font-size: 14px;" +
              "-fx-font-weight: bold;" +
              "-fx-border-radius: 6;" +
              "-fx-background-radius: 6;");
    buttonMinus.setOnAction(controller);

    Button buttonZero = new Button("0");
    buttonZero.setPrefSize(60, 60);
    buttonZero.setFont(fontButton);
    buttonZero.setStyle("-fx-text-fill: #333333;");
    buttonZero.setOnAction(controller);

    Button buttonClear = new Button("C");
    buttonClear.setPrefSize(60, 60);
    buttonClear.setFont(fontButton);
    buttonClear.setStyle(
              "-fx-background-color: #3a4f7a;" +
              "-fx-text-fill: white;" +
              "-fx-font-size: 14px;" +
              "-fx-font-weight: bold;" +
              "-fx-border-radius: 6;" +
              "-fx-background-radius: 6;");
    buttonClear.setOnAction(controller);

    Button buttonEqual = new Button("=");
    buttonEqual.setPrefSize(60, 60);
    buttonEqual.setFont(fontButton);
    buttonEqual.setStyle(
              "-fx-background-color: #3a4f7a;" +
              "-fx-text-fill: white;" +
              "-fx-font-size: 14px;" +
              "-fx-font-weight: bold;" +
              "-fx-border-radius: 6;" +
              "-fx-background-radius: 6;");
    buttonEqual.setOnAction(controller);

    Button buttonPlus = new Button("+");
    buttonPlus.setPrefSize(60, 60);
    buttonPlus.setFont(fontButton);
    buttonPlus.setStyle(
              "-fx-background-color: #3a4f7a;" +
              "-fx-text-fill: white;" +
              "-fx-font-size: 14px;" +
              "-fx-font-weight: bold;" +
              "-fx-border-radius: 6;" +
              "-fx-background-radius: 6;");
    buttonPlus.setOnAction(controller);

    grid.add(buttonSeven, 0, 0);
    grid.add(buttonEight, 1, 0);
    grid.add(buttonNine, 2, 0);
    grid.add(buttonDivide, 3, 0);

    grid.add(buttonFour, 0, 1);
    grid.add(buttonFive, 1, 1);
    grid.add(buttonSix, 2, 1);
    grid.add(buttonMulti, 3, 1);

    grid.add(buttonOne, 0, 2);
    grid.add(buttonTwo, 1, 2);
    grid.add(buttonThree, 2, 2);
    grid.add(buttonMinus, 3, 2);

    grid.add(buttonZero, 0, 3);
    grid.add(buttonClear, 1, 3);
    grid.add(buttonEqual, 2, 3);
    grid.add(buttonPlus, 3, 3);

    VBox root = new VBox(10, textField, grid);
    root.setPadding(new Insets(10));

    Scene scene = new Scene(root, 300, 400);
    primaryStage.setTitle("Calculator RPN MVC");
    primaryStage.setScene(scene);
    primaryStage.show();
  }

  public void update(String text) {
    textField.setText(text);
  }

  public void launchViewer(String[] args) {
    launch(args);
  }

}
