package com.example.demo30;


import javafx.fxml.FXML;
import javafx.scene.control.Label;
import javafx.scene.shape.Circle;
import javafx.scene.input.MouseEvent;
import javafx.event.ActionEvent;
import javafx.scene.control.Alert;
import javafx.scene.control.Alert.AlertType;

import java.util.Random;

public class HelloController {
    @FXML
    private Circle circleOne, circleTwo, circleThree, circleFour, circleFive,
            circleSix, circleSeven, circleEight, circleNine;
    @FXML
    private Label XOne, XTwo, XThree, XFour, XFive, XSix, XSeven, XEight, XNine;
    @FXML
    private Label OOne, OTwo, OThree, OFour, OFive, OSix, OSeven, OEight, ONine;
    @FXML
    private Label lblMessages;

    private char currentPlayer = 'X';  // X – игрок, O – компьютер
    private char[][] board = new char[3][3];
    private boolean gameOver = false;

    public HelloController() {
        for (int i = 0; i < 3; i++) {
            for (int j = 0; j < 3; j++) {
                board[i][j] = ' ';
            }
        }
    }

    @FXML
    public void handleCellClick(MouseEvent event) {
        if (gameOver) return; // Игра окончена – игнорируем

        // Определяем координаты клетки
        int row = -1, col = -1;
        if (event.getSource() == circleOne) { row = 0; col = 0; }
        else if (event.getSource() == circleTwo) { row = 0; col = 1; }
        else if (event.getSource() == circleThree) { row = 0; col = 2; }
        else if (event.getSource() == circleFour) { row = 1; col = 0; }
        else if (event.getSource() == circleFive) { row = 1; col = 1; }
        else if (event.getSource() == circleSix) { row = 1; col = 2; }
        else if (event.getSource() == circleSeven) { row = 2; col = 0; }
        else if (event.getSource() == circleEight) { row = 2; col = 1; }
        else if (event.getSource() == circleNine) { row = 2; col = 2; }

        // Проверка, свободна ли клетка
        if (board[row][col] != ' ') return;

        // Ход игрока (ставим крестик)
        board[row][col] = currentPlayer;
        updateBoard();

        // Проверка окончания игры после хода игрока
        if (checkWin(currentPlayer)) {
            endGame(currentPlayer);
            return;
        } else if (isBoardFull()) {
            endGame('D');
            return;
        }

        // Передаём ход компьютеру
        currentPlayer = 'O';
        playComputerMove();

        // Проверка после хода компьютера
        if (checkWin('O')) {
            endGame('O');
        } else if (isBoardFull()) {
            endGame('D');
        } else {
            currentPlayer = 'X'; // снова ход игрока
        }
    }

    private void updateBoard() {
        // Отображение крестиков (X)
        XOne.setVisible(board[0][0] == 'X');
        XTwo.setVisible(board[0][1] == 'X');
        XThree.setVisible(board[0][2] == 'X');
        XFour.setVisible(board[1][0] == 'X');
        XFive.setVisible(board[1][1] == 'X');
        XSix.setVisible(board[1][2] == 'X');
        XSeven.setVisible(board[2][0] == 'X');
        XEight.setVisible(board[2][1] == 'X');
        XNine.setVisible(board[2][2] == 'X');

        // Отображение ноликов (O) – ИСПРАВЛЕНО: используются O-метки
        OOne.setVisible(board[0][0] == 'O');
        OTwo.setVisible(board[0][1] == 'O');
        OThree.setVisible(board[0][2] == 'O');
        OFour.setVisible(board[1][0] == 'O');
        OFive.setVisible(board[1][1] == 'O');
        OSix.setVisible(board[1][2] == 'O');
        OSeven.setVisible(board[2][0] == 'O');
        OEight.setVisible(board[2][1] == 'O');
        ONine.setVisible(board[2][2] == 'O');
    }

    private boolean checkWin(char player) {
        // Горизонтали и вертикали
        for (int i = 0; i < 3; i++) {
            if (board[i][0] == player && board[i][1] == player && board[i][2] == player)
                return true;
            if (board[0][i] == player && board[1][i] == player && board[2][i] == player)
                return true;
        }
        // Диагонали
        if (board[0][0] == player && board[1][1] == player && board[2][2] == player)
            return true;
        if (board[0][2] == player && board[1][1] == player && board[2][0] == player)
            return true;
        return false;
    }

    private boolean isBoardFull() {
        for (int i = 0; i < 3; i++)
            for (int j = 0; j < 3; j++)
                if (board[i][j] == ' ') return false;
        return true;
    }

    private void endGame(char winner) {
        gameOver = true;
        String message = (winner == 'D') ? "Ничья!" : (winner == 'X') ? "You win!" : "Computer wins!";
        lblMessages.setText(message);
        Alert alert = new Alert(AlertType.INFORMATION);
        alert.setTitle("Game Over");
        alert.setHeaderText(null);
        alert.setContentText(message);
        alert.showAndWait();
    }

    private void playComputerMove() {
        Random rand = new Random();
        int row, col;
        do {
            row = rand.nextInt(3);
            col = rand.nextInt(3);
        } while (board[row][col] != ' ');
        board[row][col] = 'O';
        updateBoard();
    }

    @FXML
    public void Restart(ActionEvent event) {
        // Очищаем логическое поле
        for (int i = 0; i < 3; i++)
            for (int j = 0; j < 3; j++)
                board[i][j] = ' ';
        gameOver = false;
        currentPlayer = 'X';
        lblMessages.setText("");
        updateBoard(); // скрывает все крестики и нолики
    }
}
