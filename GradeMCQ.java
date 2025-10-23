import java.util.Scanner;

public class GradeMCQ {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        char[][] answers = {
            {'A','B','C','D','A','B'},
            {'C','D','D','A','B','D'},
            {'D','D','A','B','B','A'},
            {'C','A','D','A','B','C'} 
        };

        int students = answers.length;
        int questions = answers[0].length;

        System.out.println("Enter the key to the MCQ:");
        String line = input.nextLine().trim();
       
        String compressed = line.replaceAll("\\s+", "");
        if (compressed.length() < questions) {
            System.out.println("Key too short. Expected " + questions + " answers.");
            return;
        }

        char[] key = new char[questions];
        for (int i = 0; i < questions; i++) key[i] = Character.toUpperCase(compressed.charAt(i));

        for (int i = 0; i < questions; i++) {
            System.out.print(key[i]);
            if (i < questions - 1) System.out.print(" ");
        }
        System.out.println();

        int passThreshold = questions / 2;

        for (int s = 0; s < students; s++) {
            int correct = 0;
            for (int q = 0; q < questions; q++) {
                if (Character.toUpperCase(answers[s][q]) == key[q]) correct++;
            }
            String result = (correct >= passThreshold) ? "passed" : "failed";
            System.out.println("Student " + s + "'s correct count is " + correct + ". Therefore, he/she " + result + " the test.");
        }
    }
}