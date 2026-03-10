package org.example.cardgame;

import javafx.fxml.FXML;
import javafx.scene.control.Alert;
import javafx.scene.control.TextField;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;

import java.util.*;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class Card24Controller {

    @FXML private ImageView card1;
    @FXML private ImageView card2;
    @FXML private ImageView card3;
    @FXML private ImageView card4;

    @FXML private TextField expressionField;

    private final Random random = new Random();
    private List<Card> currentCards;

    @FXML
    public void initialize() {
        generateCards();
    }

    private void generateCards() {
        String[] suits = {"clubs", "diamonds", "hearts", "spades"};
        currentCards = new ArrayList<>();

        for (int i = 0; i < 4; i++) {
            int value = random.nextInt(13) + 1;
            String suit = suits[random.nextInt(suits.length)];
            currentCards.add(new Card(value, suit));
        }

        updateCardImages();
    }

    private void updateCardImages() {
        ImageView[] views = {card1, card2, card3, card4};

        for (int i = 0; i < 4; i++) {
            String path = "/cards/" + currentCards.get(i).getImageName();
            Image img = new Image(getClass().getResource(path).toExternalForm());
            views[i].setImage(img);
        }
    }

    @FXML
    private void onVerify() {
        String expr = expressionField.getText().trim();

        if (!numbersMatch(expr)) {
            showAlert("Invalid Expression", "Your expression must use the four card values exactly once.");
            return;
        }

        try {
            double result = ExpressionEvaluator.evaluate(expr);
            if (Math.abs(result - 24) < 0.0001) {
                showAlert("Correct!", "Your expression evaluates to 24.");
            } else {
                showAlert("Incorrect", "Your expression evaluates to: " + result);
            }
        } catch (Exception e) {
            showAlert("Error", "Invalid expression syntax.");
        }
    }

    @FXML
    private void onRefresh() {
        generateCards();
        expressionField.clear();
    }

    private List<Integer> extractNumbers(String expr) {
        List<Integer> nums = new ArrayList<>();
        Matcher m = Pattern.compile("\\d+").matcher(expr);
        while (m.find()) {
            nums.add(Integer.parseInt(m.group()));
        }
        return nums;
    }

    private boolean numbersMatch(String expr) {
        List<Integer> used = extractNumbers(expr);
        List<Integer> actual = currentCards.stream()
                .map(Card::getValue)
                .sorted()
                .toList();

        Collections.sort(used);
        return used.equals(actual);
    }

    private void showAlert(String title, String msg) {
        Alert alert = new Alert(Alert.AlertType.INFORMATION);
        alert.setTitle(title);
        alert.setHeaderText(null);
        alert.setContentText(msg);
        alert.showAndWait();
    }
}
