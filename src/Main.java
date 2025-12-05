import javafx.application.Application;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;

import java.util.Random;

public class Main extends Application {

    private Label resultLabel;
    private Random random = new Random();

    @Override
    public void start(Stage stage) {
        Label title = new Label("Jokenpô");
        title.setStyle("-fx-font-size: 24px; -fx-font-weight: bold;");

        resultLabel = new Label("Escolha uma opção...");
        resultLabel.setStyle("-fx-font-size: 18px;");

        Button btnPedra = new Button("Pedra");
        Button btnPapel = new Button("Papel");
        Button btnTesoura = new Button("Tesoura");

        btnPedra.setOnAction(e -> jogar("Pedra"));
        btnPapel.setOnAction(e -> jogar("Papel"));
        btnTesoura.setOnAction(e -> jogar("Tesoura"));

        HBox botoes = new HBox(10, btnPedra, btnPapel, btnTesoura);
        botoes.setAlignment(Pos.CENTER);

        VBox layout = new VBox(20, title, botoes, resultLabel);
        layout.setAlignment(Pos.CENTER);

        Scene scene = new Scene(layout, 350, 250);
        stage.setScene(scene);
        stage.setTitle("Jokenpô - JavaFX");
        stage.show();
    }

    private void jogar(String playerChoice) {
        String[] options = {"Pedra", "Papel", "Tesoura"};
        String cpuChoice = options[random.nextInt(3)];

        String resultado;

        if (playerChoice.equals(cpuChoice)) {
            resultado = "Empate! Ambos escolheram " + playerChoice;
        } else if (
                (playerChoice.equals("Pedra") && cpuChoice.equals("Tesoura")) ||
                        (playerChoice.equals("Papel") && cpuChoice.equals("Pedra")) ||
                        (playerChoice.equals("Tesoura") && cpuChoice.equals("Papel"))
        ) {
            resultado = "Você venceu! " + playerChoice + " vence " + cpuChoice;
        } else {
            resultado = "Você perdeu! " + cpuChoice + " vence " + playerChoice;
        }

        resultLabel.setText(resultado);
    }

    public static void main(String[] args) {
        launch();
    }
}
