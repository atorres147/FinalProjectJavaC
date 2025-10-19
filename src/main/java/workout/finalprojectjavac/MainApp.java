package workout.finalprojectjavac;

import javafx.application.Application;
import javafx.scene.Scene;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;

public class MainApp extends Application {

    @Override
    public void start(Stage stage) {
        TableView<Workout> table = new TableView<>();

        TableColumn<Workout, String> nameCol = new TableColumn<>("Exercise");
        nameCol.setCellValueFactory(new PropertyValueFactory<>("name"));

        TableColumn<Workout, Integer> durationCol = new TableColumn<>("Duration");
        durationCol.setCellValueFactory(new PropertyValueFactory<>("duration"));

        TableColumn<Workout, Integer> caloriesCol = new TableColumn<>("Calories");
        caloriesCol.setCellValueFactory(new PropertyValueFactory<>("calories"));

        table.getColumns().addAll(nameCol, durationCol, caloriesCol);

        table.getItems().addAll(
                new Workout("Running", 30, 300),
                new Workout("Yoga", 60, 200),
                new Workout("Cycling", 45, 400)
        );

        VBox root = new VBox(table);
        Scene scene = new Scene(root, 600, 400);
        stage.setScene(scene);
        stage.setTitle("Workout Tracker");
        stage.show();
    }

    public static void main(String[] args) {
        launch(args);
    }
}

