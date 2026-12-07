public class Question {
    public String prompt;
    public String level;
    public String answer;

    public Question(String prompt, String level, String answer) {
        this.prompt = prompt;
        this.level = level;
        this.answer = answer;
    }

    public String getPrompt(){
        return prompt;
    }
    
    public String getLevel(){
        return level;
    }

    public String getAnswer(){
        return answer;
    }
}

