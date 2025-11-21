

import javafx.application.Application;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;

import java.util.Random;

    

public class RockPaperScissors extends Application {

    private final Random random = new Random();
    private Label playerChoiceLabel;
    private Label computerChoiceLabel;
    private Label resultLabel;
    private int playerScore = 0;
    private int compuaterScore = 0;
    private Label playerScoreLabel = new Label("Player Score");
    private Label compuaterScoreLabel = new Label("Compuater Score");
    

    

    @Override
    public void start(Stage primaryStage) {
        // Labels
        Label titleLabel = new Label("Rock Paper Scissors");
        titleLabel.setStyle("-fx-font-size: 20px; -fx-font-weight: bold;");
     

        playerChoiceLabel = new Label("Your choice: ");
        computerChoiceLabel = new Label("Computer choice: ");
        
        
        resultLabel = new Label("Result: ");
        

        // Buttons
        Button rockButton = new Button("Rock");
        rockButton.setStyle("-fx-background-color: red;");
        Button paperButton = new Button("Paper");
        Button scissorsButton = new Button("Scissors");
        Button resetButton = new Button("Reset");

        rockButton.setOnAction(e -> playRound("Rock"));
        paperButton.setOnAction(e -> playRound("Paper"));
        scissorsButton.setOnAction(e -> playRound("Scissors"));
        resetButton.setOnAction(e -> reset());

        HBox buttonsBox = new HBox(10, rockButton, paperButton, scissorsButton);
        HBox scoreBox = new HBox(10, playerScoreLabel, compuaterScoreLabel);
        
        buttonsBox.setAlignment(Pos.CENTER);
        scoreBox.setAlignment(Pos.CENTER);

        VBox root = new VBox(15,
                scoreBox,
                titleLabel,
                buttonsBox,
                playerChoiceLabel,
                computerChoiceLabel,
                resultLabel,
                resetButton
        );
        root.setAlignment(Pos.CENTER);
        root.setPadding(new Insets(20));

        Scene scene = new Scene(root, 400, 250);

        primaryStage.setTitle("Rock Paper Scissors");
        primaryStage.setScene(scene);
        primaryStage.show();
    }

    private void playRound(String playerChoice) {
        String computerChoice = getComputerChoice();
        String result = getResult(playerChoice, computerChoice);

        playerChoiceLabel.setText("Your choice: " + playerChoice);
        computerChoiceLabel.setText("Computer choice: " + computerChoice);
        resultLabel.setText("Result: " + result);
        playerScoreLabel.setText("Player Score: "+playerScore);
        compuaterScoreLabel.setText("Computer Score: "+compuaterScore);
    }

    private String getComputerChoice() {
        int pick = random.nextInt(3); // 0, 1, or 2
        switch (pick) {
            case 0: return "Rock";
            case 1: return "Paper";
            default: return "Scissors";
        }
    }

    private String getResult(String player, String computer) {
        if (player.equals(computer)) {
            return "It's a tie!";
        }

        // Winning conditions for player
        if ((player.equals("Rock") && computer.equals("Scissors")) ||
            (player.equals("Paper") && computer.equals("Rock")) ||
            (player.equals("Scissors") && computer.equals("Paper"))) {
            playerScore+= 1;
            return "You win!";
        } else {
            compuaterScore+=1;
            return "Computer wins!";
        }
    }

    public static void main(String[] args) {
        launch(args);
    }
    
    public void reset(){
        playerScore = 0;
        compuaterScore = 0;
        
        playerScoreLabel.setText("Player Score: "+playerScore);
        compuaterScoreLabel.setText("Computer Score: "+compuaterScore);
    }
}
