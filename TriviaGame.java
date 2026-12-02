import java.util.ArrayList;
import java.util.Scanner;
import java.awt.*;
import javax.swing.*;
import java.awt.event.*;

public class TriviaGame extends JPanel implements MouseListener {
    private ArrayList<Question> list;
    private String currentLevel = "Easy";
    private int score = 0;

    public TriviaGame() {
        JFrame myFrame = new JFrame();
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
        // JOptionPane.showMessageDialog(myFrame, "Welcome to Trivia! Let's start on
        // Level: Easy");

    }

    private Question getQuestion() {
        for (Question q : list) {
            // if(q.getLevel().equals(level))
            return q;
        }
        return null;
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
        list.add(new Question("What time does someone with a full schedule get out on Friday?", "Easy", "3:05"));
        list.add(new Question("How many days of winter break do we have (including weekends)?", "Easy", "15"));
        list.add(new Question("How many offenses can you commit before your phone is taken for three days? ", "Easy",
                "3"));
        list.add(new Question("How many different preparatory drills do we do (ex: fire drill)?", "Easy", ""));
        list.add(new Question("", "Easy", " ")); // 10

        // medium
        list.add(new Question("How many student bathrooms are at AHS?", "Medium", "10"));
        list.add(new Question("How many girls sports teams are there?", "Medium", "12"));
        list.add(new Question("When was AHS founded? ", "Medium", "1934"));
        list.add(new Question("What time does fourth period start on a Monday?", "Medium", "11:25"));
        list.add(new Question("What room number is CSA?", "Medium", "310")); // 5
        list.add(new Question("", "Medium", " "));
        list.add(new Question("", "Medium", " "));
        list.add(new Question("", "Medium", " "));
        list.add(new Question("", "Medium", " "));
        list.add(new Question("", "Medium", " ")); // 10

        // hard
        list.add(new Question("Who has taught at AHS the longest?", "Hard", "Mr. Rasband"));
        list.add(new Question("What day is the CSA AP exam? (write in mm/dd/yyyy)", "Hard", "05/12/2027"));
        list.add(new Question("How many art/visual media classes are there?", "Hard", "22"));
        list.add(new Question("How many Fridays in this school year do we get off?", "Hard", "8"));
        list.add(new Question("What percent of Albany High is Asian?", "Hard", "27")); // 5
        list.add(new Question("What is Albany High's graduation rate? (write in ##%)", "Hard", "95%"));
        list.add(new Question("", "Hard", " "));
        list.add(new Question("", "Hard", " "));
        list.add(new Question("", "Hard", " ")); // 10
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
