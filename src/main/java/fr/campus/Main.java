package fr.campus;

import fr.campus.controller.GameController;
import fr.campus.data.GameSerialization;
import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import javafx.scene.layout.HBox;
import javafx.scene.layout.Region;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;

public class Main extends Application {

    public static void main(String[] args) {
        GameController controller = new GameController();
        GameSerialization serialization = new GameSerialization();

        controller.setPersistence(serialization);
        controller.play();

        //launch(args);
    }

    @Override
    public void start(Stage primaryStage) throws Exception {
//        Group root = new Group();
//        Scene scene = new Scene(root,900,700, Color.DEEPSKYBLUE);
//
//
//        stage.setResizable(false);
//
//        Text text = new Text();
//        text.setText("Campus Numérique");
//        text.setX(100);
//        text.setY(100);
//        text.setFont(Font.font("Verdana",50));
//        text.setFill(Color.GREEN);
//
//        Line line = new Line();
//        line.setStartX(200);
//        line.setStartY(200);
//        line.setEndX(500);
//        line.setEndY(200);
//        line.setStrokeWidth(5);
//        line.setStroke(Color.RED);
//        line.setRotate(45);
//
//        Rectangle rectangle = new Rectangle();
//        rectangle.setX(100);
//        rectangle.setY(100);
//        rectangle.setWidth(100);
//        rectangle.setHeight(100);
//        rectangle.setFill(Color.ORANGE);
//        rectangle.setStrokeWidth(5);
//        rectangle.setStroke(Color.BLACK);
//
//        Image image = new Image("bomb.png");
//        ImageView imageView = new ImageView(image);
//        imageView.setX(400);
//        imageView.setY(400);
//
//        root.getChildren().add(text);
//        root.getChildren().add(line);
//        root.getChildren().add(rectangle);
//        root.getChildren().add(imageView);


//        Parent root = FXMLLoader.load(getClass().getResource("/test.fxml"));
//        stage.setScene(new Scene(root));
//        stage.setTitle("Stage Demo Program");
//        stage.show();

        Scene scene = new Scene(createContents(), 400, 200);
        primaryStage.setScene(scene);
        primaryStage.show();
    }

    private Region createContents() {
        TextField inputTextField = new TextField("");
        HBox inputRow = new HBox(new Label("Name:"), inputTextField);
        inputRow.setSpacing(6);
        inputRow.setAlignment(Pos.CENTER);
        Label outputLabel = new Label("");
        Button actionButton = new Button("Hello");
        actionButton.setOnAction(evt -> outputLabel.setText("Hello " + inputTextField.getText()));
        VBox results = new VBox(20, inputRow, outputLabel, actionButton);
        results.setAlignment(Pos.CENTER);
        return results;
    }
}