import javafx.application.Application;
import javafx.geometry.Insets;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.layout.GridPane;
import javafx.stage.Stage;

public class app extends Application {
    @Override
    public void start(Stage stage) {
        // 1. Create the Layout (Grid)
        GridPane grid = new GridPane();
        grid.setPadding(new Insets(20));
        grid.setVgap(10); // Vertical gap between rows
        grid.setHgap(10); // Horizontal gap

        // 2. Create UI Components
        Label lblUser = new Label("Username:");
        TextField txtUser = new TextField();
        
        Label lblPass = new Label("Password:");
        PasswordField txtPass = new PasswordField(); // Hides characters
        
        Button btnLogin = new Button("Login");

        // 3. Add components to Grid (Column, Row)
        grid.add(lblUser, 1, 0);
        grid.add(txtUser, 2, 0);
        grid.add(lblPass, 1, 1);
        grid.add(txtPass, 2, 1);
        grid.add(btnLogin, 2, 2);

        // 4. Button Logic
        btnLogin.setOnAction(e -> {
            if(txtUser.getText().equals("admin") && txtPass.getText().equals("123")) {
                System.out.println("Login Success!");
            } else {
                System.out.println("Failed!");
            }
        });

        // 5. Show the Stage
        Scene scene = new Scene(grid, 300, 200);
        stage.setScene(scene);
        stage.setTitle("Login");
        stage.show();
    }

    public static void main(String[] args) {
        launch(args);
    }
}