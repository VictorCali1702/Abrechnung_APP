public class Main extends javafx.application.Application {

    @Override
    public void start(javafx.stage.Stage stage) {
        javafx.scene.control.Label label = new javafx.scene.control.Label("Działa!");
        javafx.scene.Scene scene = new javafx.scene.Scene(label, 400, 200);

        stage.setTitle("Test");
        stage.setScene(scene);
        stage.show();
    }

    public static void main(String[] args) {
        launch();
    }
}