import java.util.ArrayList;
import java.util.Scanner;
import java.awt.*;
import javax.swing.*;
import java.awt.event.*;

public class TriviaGame extends JPanel implements MouseListener {
    private JFrame myFrame;
    private ArrayList<Question> list;
    private String currentLevel = "Easy";
    private int score = 0;
    private boolean playing = false;

    public TriviaGame() {
        myFrame.setTitle("Parker and Abi's Trivia Game - Theme: AHS!");
        myFrame.setSize(300, 300);
        myFrame.add(this);
        myFrame.setVisible(true);

        addMouseListener(this);
        Questions();
        start();
    }

    public void paintComponent(Graphics g) {
        super.repaint();
        g.drawString("Parker and Abi's Trivia Game", 100, 50);
        g.drawString("Current Level: " + currentLevel, 100, 90);
        g.drawString("Score: " + score, 100, 120);
        g.drawString("Click to continue", 80, 150);
    }

    private void start() {
        JFrame myFrame = new JFrame();
        JOptionPane.showMessageDialog(myFrame, "Welcome to Trivia! Let's start on Level: Easy");
        playing = true;
        while(playing){
            Question q = getQuestion(currentLevel);

            if(q == null){
                JOptionPane.showMessageDialog(myFrame, "No more questions for " + currentLevel + "!");
            }
        }
    }

    private Question getQuestion(String level) {
        for (Question q : list) {
            if(q.getLevel().equals(level))
                return q;
        }
        return null;
    }

    private void askTimedQuestion(Question q, int seconds){
        Timer t = new Timer(seconds * 1000, e -> dialog.dispose()){
            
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

    public void Questions() {
        list = new ArrayList<>();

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
        list.add(new Question("Who is our leadership [ ] (write as First Name Last Initial)", "Medium", "Cassidy S"));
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

    public void mouseClicked(MouseEvent event) {
    }

    public void mouseReleased(MouseEvent event) {
    }

    public void mousePressed(MouseEvent event) {
    }

    public void mouseEntered(MouseEvent event) {
    }

    public void mouseExited(MouseEvent event) {
    }
}
