import java.util.*;
public class QuestionsService {
    Question questions[]=new Question[5];

    QuestionsService(){
        questions[0]= new Question(1,"what is java","lang","coding lang","all ","none","coding lang");
        questions[1] = new Question(2, "What is JPA?", "Java Persistence API", "Database", "ORM", "None", "Java Persistence API");
        questions[2] = new Question(3, "Which keyword is used to inherit a class in Java?", "extends", "implements", "inherit", "None", "extends");
        questions[3] = new Question(4, "Which collection class does not allow duplicates?", "List", "Set", "Map", "Queue", "Set");
        questions[4] = new Question(5, "What is the default value of a boolean in Java?", "true", "false", "null", "0", "false");
    }

    public void playQuiz(){
        int count=0;
        for(Question q: questions){
            System.out.println(q.getQuestion());
            System.out.println("Options");
            System.out.println("1. "+q.getOption1()+" 2. "+q.getOption2()+" 3. "+q.getOption3()+" 4. "+q.getOption4());
            Scanner sc =new Scanner(System.in);
            System.out.println("Please enter your answer..!");
            String result= sc.nextLine();
            if(result.equals(q.getFinaloption())){
                count=count+1;
            }
        }
        System.out.println("Hey User...! You scored "+count+" out of 5   :) ");

    }

}
