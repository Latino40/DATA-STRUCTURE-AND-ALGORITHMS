/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.snakesandladders;

/**
 *
 * @author Latino Arvie
 */
import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.HashMap;
import java.util.Map;
import java.util.Random;

public class SnakesAndLadders extends JFrame {
    
    // Game components
    private GameBoard gameBoard;
    private JPanel controlPanel;
    private JLabel diceLabel;
    private JLabel player1Status;
    private JLabel player2Status;
    private JLabel turnIndicator;
    private JButton rollButton;
    private JButton resetButton;
    private JButton exitButton;
    
    // Game state
    private int player1Position = 0;
    private int player2Position = 0;
    private int currentPlayer = 1;
    private boolean gameActive = true;
    
    // Game configuration
    private Map<Integer, Integer> snakes;
    private Map<Integer, Integer> ladders;
    private Random random;
    
    private static final int WINNING_POSITION = 100;
    private static final int BOARD_SIZE = 10;
    
    public SnakesAndLadders() {
        initGameData();
        setupSnakesAndLadders();
        initUI();
    }
    
    private void initGameData() {
        snakes = new HashMap<>();
        ladders = new HashMap<>();
        random = new Random();
    }
    
    private void setupSnakesAndLadders() {
        // Snakes (head -> tail)
        snakes.put(99, 54);
        snakes.put(95, 75);
        snakes.put(92, 68);
        snakes.put(87, 24);
        snakes.put(64, 60);
        snakes.put(62, 19);
        snakes.put(55, 34);
        snakes.put(48, 26);
        snakes.put(37, 6);
        snakes.put(29, 10);
        
        // Ladders (bottom -> top)
        ladders.put(9, 31);
        ladders.put(16, 47);
        ladders.put(18, 56);
        ladders.put(21, 42);
        ladders.put(28, 84);
        ladders.put(36, 44);
        ladders.put(51, 67);
        ladders.put(71, 91);
        ladders.put(80, 100);
    }
    
    private void initUI() {
        setTitle("Snakes and Ladders Game");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(new BorderLayout(10, 10));
        getContentPane().setBackground(new Color(50, 50, 50));
        
        // Create game board
        gameBoard = new GameBoard();
        gameBoard.setPreferredSize(new Dimension(700, 700));
        gameBoard.setBackground(new Color(255, 248, 220));
        
        // Create control panel
        controlPanel = new JPanel();
        controlPanel.setLayout(new BoxLayout(controlPanel, BoxLayout.Y_AXIS));
        controlPanel.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));
        controlPanel.setBackground(new Color(240, 248, 255));
        controlPanel.setPreferredSize(new Dimension(280, 600));
        
        // Title label
        JLabel titleLabel = new JLabel("SNAKES & LADDERS", SwingConstants.CENTER);
        titleLabel.setFont(new Font("Arial", Font.BOLD, 20));
        titleLabel.setForeground(new Color(128, 0, 0));
        titleLabel.setAlignmentX(Component.CENTER_ALIGNMENT);
        
        // Player status labels
        player1Status = new JLabel("🔴 Player 1: Position 0", SwingConstants.CENTER);
        player1Status.setFont(new Font("Arial", Font.BOLD, 14));
        player1Status.setForeground(Color.RED);
        player1Status.setAlignmentX(Component.CENTER_ALIGNMENT);
        
        player2Status = new JLabel("🔵 Player 2: Position 0", SwingConstants.CENTER);
        player2Status.setFont(new Font("Arial", Font.BOLD, 14));
        player2Status.setForeground(Color.BLUE);
        player2Status.setAlignmentX(Component.CENTER_ALIGNMENT);
        
        // Turn indicator
        turnIndicator = new JLabel("🎲 Player 1's Turn", SwingConstants.CENTER);
        turnIndicator.setFont(new Font("Arial", Font.BOLD, 16));
        turnIndicator.setForeground(Color.RED);
        turnIndicator.setBorder(BorderFactory.createLineBorder(Color.GREEN, 2));
        turnIndicator.setAlignmentX(Component.CENTER_ALIGNMENT);
        
        // Dice label
        diceLabel = new JLabel("⚀", SwingConstants.CENTER);
        diceLabel.setFont(new Font("Segoe UI Symbol", Font.BOLD, 60));
        diceLabel.setBorder(BorderFactory.createLineBorder(Color.BLACK, 2));
        diceLabel.setBackground(Color.WHITE);
        diceLabel.setOpaque(true);
        diceLabel.setAlignmentX(Component.CENTER_ALIGNMENT);
        
        // Buttons
        rollButton = new JButton("🎲 ROLL DICE");
        rollButton.setFont(new Font("Arial", Font.BOLD, 16));
        rollButton.setBackground(new Color(50, 205, 50));
        rollButton.setForeground(Color.WHITE);
        rollButton.setFocusPainted(false);
        rollButton.setAlignmentX(Component.CENTER_ALIGNMENT);
        rollButton.addActionListener(new RollDiceAction());
        
        resetButton = new JButton("🔄 RESET GAME");
        resetButton.setFont(new Font("Arial", Font.BOLD, 14));
        resetButton.setBackground(new Color(255, 165, 0));
        resetButton.setForeground(Color.WHITE);
        resetButton.setFocusPainted(false);
        resetButton.setAlignmentX(Component.CENTER_ALIGNMENT);
        resetButton.addActionListener(new ResetGameAction());
        
        exitButton = new JButton("❌ EXIT");
        exitButton.setFont(new Font("Arial", Font.BOLD, 14));
        exitButton.setBackground(new Color(220, 20, 60));
        exitButton.setForeground(Color.WHITE);
        exitButton.setFocusPainted(false);
        exitButton.setAlignmentX(Component.CENTER_ALIGNMENT);
        exitButton.addActionListener(e -> System.exit(0));
        
        // Add components to control panel
        controlPanel.add(Box.createVerticalStrut(10));
        controlPanel.add(titleLabel);
        controlPanel.add(Box.createVerticalStrut(20));
        controlPanel.add(player1Status);
        controlPanel.add(Box.createVerticalStrut(10));
        controlPanel.add(player2Status);
        controlPanel.add(Box.createVerticalStrut(20));
        controlPanel.add(turnIndicator);
        controlPanel.add(Box.createVerticalStrut(20));
        controlPanel.add(diceLabel);
        controlPanel.add(Box.createVerticalStrut(30));
        controlPanel.add(rollButton);
        controlPanel.add(Box.createVerticalStrut(10));
        controlPanel.add(resetButton);
        controlPanel.add(Box.createVerticalStrut(10));
        controlPanel.add(exitButton);
        
        // Add panels to frame
        add(gameBoard, BorderLayout.CENTER);
        add(controlPanel, BorderLayout.EAST);
        
        // Set frame properties
        pack();
        setLocationRelativeTo(null);
        setResizable(false);
    }
    
    private void updateDisplay() {
        player1Status.setText("🔴 Player 1: Position " + player1Position);
        player2Status.setText("🔵 Player 2: Position " + player2Position);
        
        if (gameActive) {
            turnIndicator.setText("🎲 Player " + currentPlayer + "'s Turn");
            if (currentPlayer == 1) {
                turnIndicator.setForeground(Color.RED);
            } else {
                turnIndicator.setForeground(Color.BLUE);
            }
        }
        
        gameBoard.repaint();
    }
    
    private int rollDice() {
        return random.nextInt(6) + 1;
    }
    
    private void movePlayer(int player, int diceValue) {
        int currentPosition = (player == 1) ? player1Position : player2Position;
        int newPosition = currentPosition + diceValue;
        
        if (newPosition > WINNING_POSITION) {
            String message = String.format("Player %d needs %d to win!", 
                player, WINNING_POSITION - currentPosition);
            JOptionPane.showMessageDialog(this, message, "Need Exact Number", 
                JOptionPane.INFORMATION_MESSAGE);
            return;
        }
        
        // Update position
        if (player == 1) {
            player1Position = newPosition;
        } else {
            player2Position = newPosition;
        }
        
        // Show movement message
        String moveMessage = String.format("Player %d rolled %d and moved from %d to %d", 
            player, diceValue, currentPosition, newPosition);
        JOptionPane.showMessageDialog(this, moveMessage, "Move", JOptionPane.INFORMATION_MESSAGE);
        
        // Check for snake or ladder
        if (snakes.containsKey(newPosition)) {
            int oldPosition = newPosition;
            newPosition = snakes.get(newPosition);
            if (player == 1) {
                player1Position = newPosition;
            } else {
                player2Position = newPosition;
            }
            String snakeMessage = String.format("🐍 SNAKE! Player %d slid from %d to %d!", 
                player, oldPosition, newPosition);
            JOptionPane.showMessageDialog(this, snakeMessage, "Snake!", JOptionPane.WARNING_MESSAGE);
        } 
        else if (ladders.containsKey(newPosition)) {
            int oldPosition = newPosition;
            newPosition = ladders.get(newPosition);
            if (player == 1) {
                player1Position = newPosition;
            } else {
                player2Position = newPosition;
            }
            String ladderMessage = String.format("🪜 LADDER! Player %d climbed from %d to %d!", 
                player, oldPosition, newPosition);
            JOptionPane.showMessageDialog(this, ladderMessage, "Ladder!", JOptionPane.INFORMATION_MESSAGE);
        }
        
        updateDisplay();
        
        // Check win condition
        if ((player == 1 && player1Position == WINNING_POSITION) ||
            (player == 2 && player2Position == WINNING_POSITION)) {
            gameActive = false;
            String winMessage = String.format("🎉🏆 PLAYER %d WINS THE GAME! 🏆🎉", player);
            JOptionPane.showMessageDialog(this, winMessage, "Game Over!", 
                JOptionPane.INFORMATION_MESSAGE);
            rollButton.setEnabled(false);
            turnIndicator.setText("🏆 GAME OVER - Player " + player + " Wins! 🏆");
            turnIndicator.setForeground(new Color(255, 215, 0));
        } else {
            // Switch player
            currentPlayer = (currentPlayer == 1) ? 2 : 1;
            updateDisplay();
        }
    }
    
    private void resetGame() {
        player1Position = 0;
        player2Position = 0;
        currentPlayer = 1;
        gameActive = true;
        diceLabel.setText("⚀");
        rollButton.setEnabled(true);
        updateDisplay();
        turnIndicator.setText("🎲 Player 1's Turn");
        turnIndicator.setForeground(Color.RED);
        JOptionPane.showMessageDialog(this, "Game Reset! Starting fresh!", 
            "Reset", JOptionPane.INFORMATION_MESSAGE);
    }
    
    // Inner class for game board
    private class GameBoard extends JPanel {
        private static final int CELL_SIZE = 65;
        private static final int OFFSET = 30;
        
        @Override
        protected void paintComponent(Graphics g) {
            super.paintComponent(g);
            Graphics2D g2d = (Graphics2D) g;
            g2d.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
            
            drawBoard(g2d);
            drawSnakesAndLadders(g2d);
            drawPieces(g2d);
        }
        
        private void drawBoard(Graphics2D g) {
            for (int row = 0; row < BOARD_SIZE; row++) {
                for (int col = 0; col < BOARD_SIZE; col++) {
                    int x = col * CELL_SIZE + OFFSET;
                    int y = row * CELL_SIZE + OFFSET;
                    int cellNumber = getCellNumber(row, col);
                    
                    // Alternate cell colors
                    if ((row + col) % 2 == 0) {
                        g.setColor(new Color(255, 248, 220));
                    } else {
                        g.setColor(new Color(255, 235, 205));
                    }
                    g.fillRect(x, y, CELL_SIZE - 2, CELL_SIZE - 2);
                    
                    // Cell border
                    g.setColor(Color.BLACK);
                    g.drawRect(x, y, CELL_SIZE - 2, CELL_SIZE - 2);
                    
                    // Cell number
                    g.setFont(new Font("Arial", Font.PLAIN, 11));
                    g.setColor(Color.DARK_GRAY);
                    g.drawString(String.valueOf(cellNumber), x + 3, y + 12);
                }
            }
        }
        
        private int getCellNumber(int row, int col) {
            int number;
            if (row % 2 == 0) {
                number = (BOARD_SIZE - row) * BOARD_SIZE - col;
            } else {
                number = (BOARD_SIZE - row) * BOARD_SIZE - (BOARD_SIZE - 1 - col);
            }
            return number;
        }
        
        private void drawSnakesAndLadders(Graphics2D g) {
            // Draw snakes
            for (Map.Entry<Integer, Integer> snake : snakes.entrySet()) {
                int start = snake.getKey();
                int end = snake.getValue();
                Point startPoint = getPositionCoordinates(start);
                Point endPoint = getPositionCoordinates(end);
                
                g.setColor(new Color(139, 0, 0));
                g.setStroke(new BasicStroke(3));
                
                // Draw snake body
                int[] xPoints = {startPoint.x, (startPoint.x + endPoint.x) / 2, endPoint.x};
                int[] yPoints = {startPoint.y, (startPoint.y + endPoint.y) / 2 + 15, endPoint.y};
                g.drawPolyline(xPoints, yPoints, 3);
                
                // Draw snake head
                g.fillOval(startPoint.x - 6, startPoint.y - 6, 12, 12);
                g.setColor(Color.RED);
                g.fillOval(startPoint.x - 4, startPoint.y - 4, 8, 8);
            }
            
            // Draw ladders
            for (Map.Entry<Integer, Integer> ladder : ladders.entrySet()) {
                int start = ladder.getKey();
                int end = ladder.getValue();
                Point startPoint = getPositionCoordinates(start);
                Point endPoint = getPositionCoordinates(end);
                
                g.setColor(new Color(0, 100, 0));
                g.setStroke(new BasicStroke(3));
                
                // Draw ladder rails
                g.drawLine(startPoint.x - 8, startPoint.y, endPoint.x - 8, endPoint.y);
                g.drawLine(startPoint.x + 8, startPoint.y, endPoint.x + 8, endPoint.y);
                
                // Draw ladder rungs
                for (int i = 1; i <= 4; i++) {
                    double t = i / 5.0;
                    int x1 = (int)(startPoint.x - 8 + (endPoint.x - startPoint.x) * t);
                    int y1 = (int)(startPoint.y + (endPoint.y - startPoint.y) * t);
                    int x2 = (int)(startPoint.x + 8 + (endPoint.x - startPoint.x) * t);
                    int y2 = (int)(startPoint.y + (endPoint.y - startPoint.y) * t);
                    g.drawLine(x1, y1, x2, y2);
                }
            }
        }
        
        private Point getPositionCoordinates(int position) {
            if (position == 0) {
                return new Point(OFFSET - 15, BOARD_SIZE * CELL_SIZE + OFFSET);
            }
            
            int pos = position - 1;
            int row = BOARD_SIZE - 1 - (pos / BOARD_SIZE);
            int col;
            
            if ((BOARD_SIZE - 1 - row) % 2 == 0) {
                col = pos % BOARD_SIZE;
            } else {
                col = BOARD_SIZE - 1 - (pos % BOARD_SIZE);
            }
            
            int x = col * CELL_SIZE + OFFSET + CELL_SIZE / 2;
            int y = row * CELL_SIZE + OFFSET + CELL_SIZE / 2;
            
            return new Point(x, y);
        }
        
        private void drawPieces(Graphics2D g) {
            // Draw Player 2 first (so it appears under Player 1 if on same cell)
            if (player2Position > 0) {
                Point p2Pos = getPositionCoordinates(player2Position);
                g.setColor(new Color(0, 0, 255, 200));
                g.fillOval(p2Pos.x - 12, p2Pos.y - 12, 24, 24);
                g.setColor(Color.WHITE);
                g.setFont(new Font("Arial", Font.BOLD, 12));
                g.drawString("P2", p2Pos.x - 5, p2Pos.y + 5);
                g.setColor(Color.BLUE);
                g.drawOval(p2Pos.x - 12, p2Pos.y - 12, 24, 24);
            }
            
            // Draw Player 1
            if (player1Position > 0) {
                Point p1Pos = getPositionCoordinates(player1Position);
                g.setColor(new Color(255, 0, 0, 200));
                g.fillOval(p1Pos.x - 12, p1Pos.y - 12, 24, 24);
                g.setColor(Color.WHITE);
                g.setFont(new Font("Arial", Font.BOLD, 12));
                g.drawString("P1", p1Pos.x - 5, p1Pos.y + 5);
                g.setColor(Color.RED);
                g.drawOval(p1Pos.x - 12, p1Pos.y - 12, 24, 24);
            }
        }
    }
    
    // Action listener for roll dice button
    private class RollDiceAction implements ActionListener {
        private Timer animationTimer;
        private int animationCount = 0;
        private int finalDiceValue = 0;
        private String[] diceFaces = {"⚀", "⚁", "⚂", "⚃", "⚄", "⚅"};
        
        @Override
        public void actionPerformed(ActionEvent e) {
            if (!gameActive) {
                JOptionPane.showMessageDialog(SnakesAndLadders.this, 
                    "Game is over! Click Reset to play again.", 
                    "Game Over", JOptionPane.WARNING_MESSAGE);
                return;
            }
            
            finalDiceValue = rollDice();
            animationCount = 0;
            rollButton.setEnabled(false);
            
            if (animationTimer != null && animationTimer.isRunning()) {
                animationTimer.stop();
            }
            
            animationTimer = new Timer(100, new ActionListener() {
                @Override
                public void actionPerformed(ActionEvent evt) {
                    if (animationCount < 8) {
                        int tempRoll = random.nextInt(6) + 1;
                        diceLabel.setText(diceFaces[tempRoll - 1]);
                        animationCount++;
                    } else {
                        animationTimer.stop();
                        diceLabel.setText(diceFaces[finalDiceValue - 1]);
                        movePlayer(currentPlayer, finalDiceValue);
                        rollButton.setEnabled(true);
                    }
                }
            });
            animationTimer.start();
        }
    }
    
    // Action listener for reset button
    private class ResetGameAction implements ActionListener {
        @Override
        public void actionPerformed(ActionEvent e) {
            resetGame();
        }
    }
    
    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            try {
                UIManager.setLookAndFeel(UIManager.getSystemLookAndFeelClassName());
            } catch (Exception e) {
                e.printStackTrace();
            }
            new SnakesAndLadders().setVisible(true);
        });
    }
}