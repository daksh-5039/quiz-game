import java.util.Scanner;

public class QuestionService {

    Question questions[] = new Question[5];
    int[] userAnswers = new int[5];

    public QuestionService(){
        questions[0] = new Question(1, "Size of int?", 1, 2, 4, 8, 4);
        questions[1] = new Question(2, "Size of long?", 1, 2, 4, 8, 8);
        questions[2] = new Question(3, "Size of char?", 1, 2, 4, 8, 2);
        questions[3] = new Question(4, "Size of byte?", 1, 2, 4, 8, 1);
        questions[4] = new Question(5, "Size of double?", 1, 2, 4, 8, 8);
    }

    public void getQuestion(){
        for(Question q : questions){
            System.out.println("Question no. " + q.getId());
            System.out.println(q.getQuestion());
            q.getOptions();

            Scanner sc = new Scanner(System.in);
            userAnswers[q.getId()-1] = sc.nextInt();

        }
    }
    public void getScore(){
        int score = 0;
        int i = 0;
        for(Question q : questions){
            if(q.getAnswer() == userAnswers[i]){
                score++;
            }
            i++;
        }
        System.out.println("Your score is " + score);
    }

}
