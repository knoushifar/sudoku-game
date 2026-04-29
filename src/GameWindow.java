import java.awt.event.*;

import java.awt.*;

import javax.swing.*;

import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.TimeZone;

public class GameWindow extends JFrame {
    private JMenuBar menuBar;
    private JMenu appMenu;
    private JMenuItem restartGameMenuItem;
    private JMenu newGameMenu;
    private JMenuItem newGameEasyMenuItem;
    private JMenuItem newGameMediumMenuItem;
    private JMenuItem newGameHardMenuItem;
    private JMenuItem oneWrongMenuItem;
    private JMenuItem scoreTableMenuItem;
    private JMenuItem exitGameMenuItem;

    private Sudoku game = new Sudoku();
    private int selectedCell;
    GameTablePanel gameTablePanel;

    private JPanel gameOptions;
    private int seconds;
    private SimpleDateFormat df;
    private JLabel timerDisplay;
    private Timer timer;
    private JButton timerstart;
    ChoicePanel choicePanel;
    private JButton speedSolve;

    public GameWindow() {
        super("Sudoku Game");

        restartGameMenuItem = new JMenuItem("Restart");
        restartGameMenuItem.addActionListener(new RestartGameActionListener());

        newGameEasyMenuItem = new JMenuItem("Easy");
        newGameEasyMenuItem.addActionListener(new NewGameActionListener());
        newGameMediumMenuItem = new JMenuItem("Medium");
        newGameMediumMenuItem.addActionListener(new NewGameActionListener());
        newGameHardMenuItem = new JMenuItem("Hard");
        newGameHardMenuItem.addActionListener(new NewGameActionListener());
        newGameMenu = new JMenu("New game");
        newGameMenu.add(newGameEasyMenuItem);
        newGameMenu.add(newGameMediumMenuItem);
        newGameMenu.add(newGameHardMenuItem);

        oneWrongMenuItem = new JMenuItem("First wrong, last one");
        oneWrongMenuItem.addActionListener(new OneWrongActionListener());

        scoreTableMenuItem = new JMenuItem("Score table");
        scoreTableMenuItem.addActionListener(new ScoreTableActionListener());
        exitGameMenuItem = new JMenuItem("Exit");
        exitGameMenuItem.addActionListener(new CloseActionListener());

        appMenu = new JMenu("Menu");
        appMenu.add(restartGameMenuItem);
        appMenu.add(newGameMenu);
        appMenu.add(oneWrongMenuItem);
        appMenu.add(scoreTableMenuItem);
        appMenu.add(exitGameMenuItem);

        menuBar = new JMenuBar();
        menuBar.add(appMenu);

        setJMenuBar(menuBar);

        gameTablePanel = new GameTablePanel();
        getContentPane().add(gameTablePanel, BorderLayout.CENTER);
        
        JPanel timerPanel = new JPanel();
        timerPanel.setLayout(new BoxLayout(timerPanel, BoxLayout.PAGE_AXIS));
        timerPanel.setBorder(BorderFactory.createTitledBorder(" Timer "));

        JPanel timePanel = new JPanel(new FlowLayout(FlowLayout.LEADING));
        timerPanel.add(timePanel);

        JPanel solvePanel = new JPanel(new FlowLayout(FlowLayout.LEADING));
        solvePanel.setBorder(BorderFactory.createTitledBorder("Option"));
        speedSolve = new JButton("Speed Solve");
        speedSolve.addActionListener(new SpeedSolveActionListener());
        speedSolve.setHorizontalAlignment(JButton.LEFT);
        solvePanel.add(speedSolve);

        timerDisplay = new JLabel();
        timerDisplay.setHorizontalAlignment(JLabel.RIGHT);
        timePanel.add(timerDisplay, BorderLayout.SOUTH);

        timer = new Timer(1000, new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                setTimer();
                seconds++;
            }
        });
        timerstart = new JButton("Start");
        timerstart.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {

                if(timer.isRunning()) {
                    timer.stop();
                    timerstart.setText("Start");
                }else {
                    timer.start();
                    timerstart.setText("Stop");
                }
            }
        });
        timePanel.add(timerstart);

        timePanel.add(timerstart);

        df = new SimpleDateFormat("HH:mm:ss"); // HH for 0-23
        df.setTimeZone(TimeZone.getTimeZone("GMT"));

        resetTimer();
        pack();
        setVisible(true);

        JSeparator separator = new JSeparator();
        separator.setMaximumSize(new Dimension(300, 350));

        choicePanel = new ChoicePanel();
        choicePanel.setMinimumSize(new Dimension(300,220));
        choicePanel.setMaximumSize(new Dimension(300,240));
        choicePanel.setBorder(BorderFactory.createTitledBorder("Choose answer"));

        gameOptions = new JPanel();
        gameOptions.add(timerPanel);
        gameOptions.add(solvePanel);
        gameOptions.add(separator);
        gameOptions.add(choicePanel, new BoxLayout(choicePanel, BoxLayout.PAGE_AXIS));
        gameOptions.setLayout(new BoxLayout(gameOptions, BoxLayout.Y_AXIS));
        getContentPane().add(gameOptions, BorderLayout.EAST);

        setSize(600, 450);
        setLocation(400, 200);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setVisible(true);
    }
    private void setTimer() {
        Date d = new Date(seconds * 1000L);
        String time = df.format(d);
        timerDisplay.setText(time);
    }

    private void resetTimer() {

        if(timer.isRunning()) {
            timer.stop();
        }
        timerstart.setText("Start");
        seconds = 0;
        setTimer();
    }
    
    private class GameTablePanel extends JPanel {
        public GameTablePanel() {
            super();
        }

        public void DrawTablePanel() {
            this.removeAll();
            setLayout(new GridLayout(9, 9));
            for (int row = 0; row <= 8; row++) {
                for (int column = 0; column <= 8; column++) {
                    JButton cell = new JButton();
                    if (game.Board[row][column] != 0) {
                        cell.setText(String.valueOf(game.Board[row][column]));
                    }

                    if (game.Puzzle[row][column] != 0) {
                        cell.setBackground(Color.GRAY);
                    } else {
                        cell.setBackground(Color.WHITE);
                    }
                    cell.setActionCommand(String.valueOf(row * 9 + column));
                    cell.addActionListener(new CellActionListener());
                    add(cell, BorderLayout.CENTER);
                }
            }
            this.revalidate();
            this.repaint();
            return;
        }
    }
    

    private class SpeedSolveActionListener implements ActionListener {
        public void actionPerformed(ActionEvent e) {
            game.SpeedSolve();
            gameTablePanel.DrawTablePanel();
        }
    }
    
    private class ChoicePanel extends JPanel {
        public ChoicePanel() {
            super();
            this.setLayout(new GridLayout(3, 3));
            for (int choice = 1; choice <= 9; choice++) {
                JButton choiceButton = new JButton();
                choiceButton.setText(String.valueOf(choice));
                choiceButton.setActionCommand(String.valueOf(choice));
                choiceButton.addActionListener(new ChoiceActionListener());
                add(choiceButton, BorderLayout.CENTER);
            }
        }
    }

    private class ChoiceActionListener implements ActionListener {
        public void actionPerformed(ActionEvent e) {
            if (selectedCell < 0) {
                return;
            }
            int choice = Integer.valueOf(e.getActionCommand());
            int selectedCellRow = selectedCell / 9;
            int selectedCellColumn = selectedCell % 9;
            game.Move(selectedCellRow, selectedCellColumn, choice);
            gameTablePanel.DrawTablePanel();
            if (game.GameStatus == Sudoku.Status.Win) {
                JOptionPane.showMessageDialog(rootPane, "You won!");
                timer.stop();
            } else if (game.GameStatus == Sudoku.Status.Fail) {
                JOptionPane.showMessageDialog(rootPane, "You lost, Try harder!");
                timer.stop();
            }
        }
    }

    private class RestartGameActionListener implements ActionListener {
        public void actionPerformed(ActionEvent e) {
            game.Restart();
            resetTimer();
            gameTablePanel.DrawTablePanel();
        }
    }
    
    private class NewGameActionListener implements ActionListener {
        public void actionPerformed(ActionEvent e) {
            if (e.getActionCommand() == "Easy") {
                game.New(Sudoku.Difficulty.Easy);
            } else if (e.getActionCommand() == "Medium") {
                game.New(Sudoku.Difficulty.Medium);
            } else {
                game.New(Sudoku.Difficulty.Hard);

            }
            resetTimer();
            gameTablePanel.DrawTablePanel();
            add(gameTablePanel, BorderLayout.CENTER);
        }
    }
    
    private class CellActionListener implements ActionListener {
        public void actionPerformed(ActionEvent e) {
            selectedCell = Integer.valueOf(e.getActionCommand());
            int selectedCellRow = selectedCell / 9;
            int selectedCellColumn = selectedCell % 9;
            if (game.Puzzle[selectedCellRow][selectedCellColumn] != 0) {
                selectedCell = -1;
            }
        }
    }

    private class OneWrongActionListener implements ActionListener {
        public void actionPerformed(ActionEvent e) {
            game.OneWrong = !game.OneWrong;
            if (game.OneWrong) {
                JOptionPane.showMessageDialog(rootPane, "First wrong is the last one.");
            } else {
                JOptionPane.showMessageDialog(rootPane, "One wrong mode is off.");
            }
        }
    }

    private class ScoreTableActionListener implements ActionListener {
        public void actionPerformed(ActionEvent e) {
            
        }
    }
    
    private class CloseActionListener implements ActionListener {
        public void actionPerformed(ActionEvent e) {
            System.exit(NORMAL);
        }
    }
}
