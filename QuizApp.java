import java.util.*;

class Question {
        String question;
        List<String> options;
        String correctAnswer;

        public Question(String question, List<String> options, String correctAnswer) {
                this.question = question;
                this.options = options;
                this.correctAnswer = correctAnswer;
        }
}

public class QuizApp {
        public static void main(String[] args) {
                Scanner sc = new Scanner(System.in);

                List<Question> questions = new ArrayList<>();

                // ---- 15 Questions ----
                questions.add(new Question("1. What are Java loops?",
                                Arrays.asList("a) Control statements", "b) Classes", "c) Interfaces", "d) Packages"),
                                "a"));
                questions.add(new Question("2. What is enhanced for-loop?",
                                Arrays.asList("a) for loop", "b) foreach loop", "c) while loop", "d) do-while loop"),
                                "b"));
                questions.add(new Question("3. What is ArrayList?",
                                Arrays.asList("a) Array", "b) Linked List", "c) Resizable Array", "d) Set"), "c"));
                questions.add(new Question("4. How to iterate using iterators?",
                                Arrays.asList("a) next()", "b) previous()", "c) hasNext()", "d) All of the above"),
                                "d"));
                questions.add(new Question("5. How to shuffle elements in Java?",
                                Arrays.asList("a) Collections.shuffle()", "b) Arrays.shuffle()", "c) Random.shuffle()",
                                                "d) None"),
                                "a"));

                questions.add(new Question("6. How is a switch-case different from if-else?",
                                Arrays.asList("a) Works with multiple conditions", "b) Works only with strings",
                                                "c) Faster for multiple discrete values", "d) Both a and c"),
                                "d"));
                questions.add(new Question("7. What are collections in Java?",
                                Arrays.asList("a) Framework for storing/manipulating data", "b) Arrays",
                                                "c) Packages", "d) None"),
                                "a"));
                questions.add(new Question("8. Which interface does List extend?",
                                Arrays.asList("a) Set", "b) Collection", "c) Map", "d) Iterator"), "b"));
                questions.add(new Question("9. Which class is synchronized?",
                                Arrays.asList("a) ArrayList", "b) HashMap", "c) Vector", "d) HashSet"), "c"));
                questions.add(new Question("10. What is a Map in Java?",
                                Arrays.asList("a) Collection of key-value pairs", "b) Ordered list",
                                                "c) Sorted array", "d) None"),
                                "a"));
                questions.add(new Question("11. Which Map allows null key?",
                                Arrays.asList("a) HashMap", "b) TreeMap", "c) Hashtable", "d) None"), "a"));
                questions.add(new Question("12. Which loop is entry-controlled?",
                                Arrays.asList("a) do-while", "b) for", "c) while", "d) Both b and c"), "d"));
                questions.add(new Question("13. How to sort a list in Java?",
                                Arrays.asList("a) Collections.sort()", "b) Arrays.sort()",
                                                "c) List.sort()", "d) All of these"),
                                "d"));
                questions.add(new Question("14. Default value of int in Java?",
                                Arrays.asList("a) 1", "b) 0", "c) null", "d) undefined"), "b"));
                questions.add(new Question("15. Which keyword is used to inherit a class?",
                                Arrays.asList("a) implements", "b) extends", "c) inherit", "d) super"), "b"));

                int score = 0;

                // Ask questions
                for (Question q : questions) {
                        System.out.println(q.question);
                        for (String opt : q.options) {
                                System.out.println(opt);
                        }
                        System.out.print("Enter your answer (a/b/c/d): ");
                        String userAns = sc.nextLine().trim().toLowerCase();

                        if (userAns.equals(q.correctAnswer)) {
                                System.out.println("✅ Correct!\n");
                                score++;
                        } else {
                                System.out.println("❌ Wrong! Correct Answer: " + q.correctAnswer + "\n");
                        }
                }

                // Result
                System.out.println("🎯 Quiz Completed!");
                System.out.println("Your Score: " + score + "/" + questions.size());
                double percentage = (score * 100.0) / questions.size();
                System.out.println("Percentage: " + percentage + "%");

                sc.close();
        }
}
