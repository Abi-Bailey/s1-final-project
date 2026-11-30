import java.util.ArrayList;
import java.util.Scanner;

public class TriviaGame{
    private ArrayList<Question> list; 
    public TriviaGame(){    
    list = new ArrayList<>();

    list.add(new Question("How many students are there at AHS (to the nearest hundred)?", "Easy", "1200"));
    list.add(new Question("How many high schools are located on Albany High campus?", "Easy", "2"));
    list.add(new Question("", "Easy", ""));
    list.add(new Question("", "Easy", " "));
    list.add(new Question("", "Easy", " ")); //5
    list.add(new Question("", "Easy", " "));
    list.add(new Question("", "Easy", " ")); 
    list.add(new Question("", "Easy", " "));
    list.add(new Question("", "Easy", " "));
    list.add(new Question("", "Easy", " ")); //10

    list.add(new Question("How many student bathrooms are at AHS?", "Medium", ""));
    list.add(new Question("", "Medium", " "));
    list.add(new Question("", "Medium", " "));
    list.add(new Question("", "Medium", " "));
    list.add(new Question("", "Medium", " ")); //5
    list.add(new Question("", "Medium", " "));
    list.add(new Question("", "Medium", " "));
    list.add(new Question("", "Medium", " "));
    list.add(new Question("", "Medium", " "));
    list.add(new Question("", "Medium", " ")); //10

    list.add(new Question("", "Hard", " "));
    list.add(new Question("", "Hard", " "));
    list.add(new Question("", "Hard", " "));
    list.add(new Question("", "Hard", " "));
    list.add(new Question("", "Hard", " ")); //5
    list.add(new Question("", "Hard", " "));
    list.add(new Question("", "Hard", " "));
    list.add(new Question("", "Hard", " "));
    list.add(new Question("", "Hard", " "));
    list.add(new Question("", "Hard", " ")); //10
    }
}

