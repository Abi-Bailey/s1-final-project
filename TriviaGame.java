import java.util.ArrayList;
import java.awt.*;
import javax.swing.*;

public class TriviaGame extends JFrame {
    private ArrayList<Question> list = new ArrayList<>();
    private String currentLevel = "Easy";
    private Question currentQuestion;
    private int score = 0;
    private int secondsLeft = 15;
    private int questionIndex = 0;
    private int easyQuestionI = 0;
    private int mediumQuestionI = 0;
    private int hardQuestionI = 0;
    private Timer countdown;

    private JLabel questionDisplay;
    private JLabel timerDisplay;
    private JLabel scoreboard;
    private JTextField answerField;
    private JButton submitButton;
    private JButton startButton;
    private JComboBox<String> difficultyBox;

    public TriviaGame() {
        setTitle("Parker and Abi's Trivia Game - Theme: AHS!");
        setSize(550, 300);

        JPanel main = new JPanel();
        main.setLayout(new GridLayout(8, 1));

        difficultyBox = new JComboBox<>(
            new String[]{"Easy", "Medium", "Hard"}
        );
        startButton = new JButton("Begin Game");
         
        questionDisplay = new JLabel(
            "Welcome to Trivia! Choose a level to begin.",
            SwingConstants.CENTER
        );
        timerDisplay = new JLabel("Time: 15", SwingConstants.CENTER);
        scoreboard = new JLabel("Score: 0", SwingConstants.CENTER);

        answerField = new JTextField(15);
        submitButton = new JButton("Submit Answer");
        
        main.add(new JLabel("Select Difficulty: ", SwingConstants.CENTER));
        main.add(difficultyBox);
        main.add(startButton);
        main.add(questionDisplay);
        main.add(timerDisplay);
        main.add(scoreboard);
        main.add(answerField);
        main.add(submitButton);

        add(main);

        Questions();

        startButton.addActionListener(e -> startGame());
        submitButton.addActionListener(e -> checkAnswer(false));

        answerField.setEnabled(false);
        submitButton.setEnabled(false);
        setVisible(true);
    }

    // public void paintComponent(Graphics g) {
    //     super.repaint();
    //     g.drawString("Parker and Abi's Trivia Game", 100, 50);
    //     g.drawString("Current Level: " + currentLevel, 100, 90);
    //     g.drawString("Score: " + score, 100, 120);
    //     g.drawString("Click to continue", 80, 150);
    // }

    private void startGame() {
        currentLevel = (String) difficultyBox.getSelectedItem();
        score = 0;
        int easyQuestionI = 0;
        int mediumQuestionI = 0;
        int hardQuestionI = 0;

        scoreboard.setText("Score: " + score);
        difficultyBox.setEnabled(false);
        startButton.setEnabled(false);
     

        showNextQuestion();
        }

    private Question getQuestion(String level) {
        int index = 0;
        
        if(level.equals("Easy")){
            index = easyQuestionI;
        } else if(level.equals("Medium")){
            index = mediumQuestionI;
        } else{
            index = hardQuestionI;
        }

        int count = 0;
        
        for (Question q : list) {
            
            if(q.getLevel().equals(level)){
                if(count == index){
                    if(level.equals("Easy")){
                        easyQuestionI++;
                    } else if(level.equals("Medium")){
                        mediumQuestionI++;
                    }else{
                        hardQuestionI++;
                    }
                        return q;
                }
        count++;
            }}
        return null;
    }

    private void showNextQuestion(){
        currentQuestion = getQuestion(currentLevel);

        if(currentQuestion == null){
            endGame("No more questions for " + currentLevel + "!");
            return;
        }
        questionDisplay.setText(currentQuestion.getPrompt());
        answerField.setText("");
        answerField.setEnabled(true);
        submitButton.setEnabled(true);
        answerField.requestFocusInWindow();
        startTimer();
    }

    private void startTimer(){
        if (countdown != null) {
            countdown.stop();
        }

        secondsLeft = 15;
        timerDisplay.setText("Time: " + secondsLeft);

        countdown = new Timer(1000, e -> {
            secondsLeft--;
            timerDisplay.setText("Time: " + secondsLeft);

            if(secondsLeft <= 0){
                countdown.stop();
                checkAnswer(true);
            }
        });
        countdown.start();
    }

    private void checkAnswer(boolean timerEnded){
        String userAnswer;

        if(timerEnded){
            userAnswer = "";
        } else{
            userAnswer = answerField.getText().trim();
        }

        if(userAnswer.equalsIgnoreCase(currentQuestion.getAnswer())){
            score++;
            scoreboard.setText("Score: " + score);
            JOptionPane.showMessageDialog(this, "Correct! You earned 1 point!");
            chooseNextLevel();
        }else{
            if(timerEnded){
                JOptionPane.showMessageDialog(this, "No time left! Incorrect.");
            }else {
                JOptionPane.showMessageDialog(this, "Incorrect! The correct answer is: " + currentQuestion.getAnswer());
            }
            currentLevel = levelDown(currentLevel);
            showNextQuestion();
        }
    }

    private void chooseNextLevel(){
        String[] options;
        if(currentLevel.equals("Easy")){
            options = new String[]{"Continue Easy", "Level Up: Medium", "End Game"};
        }else if(currentLevel.equals("Medium")){
            options = new String[]{"Continue Medium", "Level Up: Hard", "End Game"};
        }else{
            options = new String[]{"Continue Hard", "End Game"};
        }

        String choice = (String) JOptionPane.showInputDialog(this, "Select an option", "Choose Your Next Level", JOptionPane.QUESTION_MESSAGE, null, options, options[0]);
        if(choice == null || choice.equals("End Game")){
            endGame("Thanks for playing!");
        }else if(choice.equals("Continue Easy") || choice.equals("Continue Medium") || choice.equals("Continue Hard")){
            showNextQuestion();
        }else{
            currentLevel = levelUp(currentLevel);
            showNextQuestion();
        }
    }

    private String levelUp(String current) {
        if (current.equals("Easy"))
            return "Medium";
        if (current.equals("Medium"))
            return "Hard";
        return "Hard";
    }

    private String levelDown(String current) {
        if (current.equals("Hard"))
            return "Medium";
        if (current.equals("Medium"))
            return "Easy";
        return "Easy";
    }

    private void endGame(String message) {
        countdown.stop();
        currentQuestion = null;

        JOptionPane.showMessageDialog(this, "Game Over! Your Final score is: " + score);
        questionDisplay.setText("Game Over! Start a new game?");
        timerDisplay.setText("Time: --");

        answerField.setText("");
        answerField.setEnabled(false);
        submitButton.setEnabled(false);
        startButton.setEnabled(true);
        startButton.setText("Play Again");
        difficultyBox.setEnabled(true);
    }

    public void Questions() {
        // Easy
        list.add(new Question("How many students are there at AHS (to the nearest hundred)?", "Easy", "1200"));
        list.add(new Question("How many high schools are located on Albany High campus?", "Easy", "2"));
        list.add(new Question("Which current class (graduation year) at AHS has the most students?", "Easy", "2029"));
        list.add(new Question("Which teacher went to Brown?", "Easy", "Mr. Neilson"));
        list.add(new Question("Who is our superintendent?", "Easy", "Sarah Stone")); // 5
        list.add(new Question("What time does someone with a full schedule get out on Friday? (write as #:##)", "Easy", "3:05"));
        list.add(new Question("How many days of winter break do we have (including weekends)?", "Easy", "15"));
        list.add(new Question("How many offenses can you commit before your phone is taken for three days? ", "Easy", "3"));
        list.add(new Question("How many different preparatory drills do we do (ex: fire drill)?", "Easy", "3"));
        list.add(new Question("How many different colors are in the AHS logo?", "Easy", "3")); // 10

        // medium
        list.add(new Question("How many student bathrooms are at AHS?", "Medium", "10"));
        list.add(new Question("How many girls sports teams are there?", "Medium", "12"));
        list.add(new Question("When was AHS founded? ", "Medium", "1934"));
        list.add(new Question("What time does fourth period start on a Monday?", "Medium", "11:25"));
        list.add(new Question("What room number is CSA?", "Medium", "310")); // 5
        list.add(new Question("How many Fridays in this school year do we get off?", "Medium", "8"));
        list.add(new Question("How many students are named Sophia at AHS?", "Medium", "9"));
        list.add(new Question("Who is our leadership Commissioner of Outreach and Elections? (write as First Name Last Initial)", "Medium", "Cassidy S"));
        list.add(new Question("How many breaks (including lunch) do we have in a normal, 5-day week?", "Medium", "11"));
        list.add(new Question("How many passing periods do we have in a normal, 5-day week?", "Medium", "18")); // 10

        // hard
        list.add(new Question("Who has taught at AHS the longest?", "Hard", "Mr. Rasband"));
        list.add(new Question("What day is the CSA AP exam? (write as mm/dd/yyyy)", "Hard", "05/12/2027"));
        list.add(new Question("How many art/visual media classes are there?", "Hard", "22"));
        list.add(new Question("What percent of Albany High is Asian?", "Hard", "27"));
        list.add(new Question("What is Albany High's graduation rate? (write as ##%)", "Hard", "95%")); // 5
        list.add(new Question("What are the official book room hours? (write as ##:## - ##:##)", "Hard", "10:00 - 04:30"));
        list.add(new Question("What is the official school phone number? (write as (###)-###-####)", "Hard", "(510)-558-2500"));
        list.add(new Question("How many gallons can the outdoor pool hold? (round to the nearest ten thousand)", "Hard", "370,000"));
        list.add(new Question("How many different types of chairs are at AHS?", "Hard", "14"));
        list.add(new Question("Who is the secretary of the Sisyphus Philosophy Club? (write as First Name Last Initial)", "Hard", "Michael L")); // 10
    }

//     public void mouseClicked(MouseEvent event) {
//     }

//     public void mouseReleased(MouseEvent event) {
//     }

//     public void mousePressed(MouseEvent event) {
//     }

//     public void mouseEntered(MouseEvent event) {
//     }

//     public void mouseExited(MouseEvent event) {
//     }
}
