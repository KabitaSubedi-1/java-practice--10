public class PracticeJava {
    public static void main(String[] args) {
        int[] scores = {78, 92, 65, 88, 95, 73};

        System.out.println("Java Practice 10");
        System.out.println("Score report");
        System.out.println();

        int total = 0;
        int passedCount = 0;
        int highestScore = scores[0];

        for (int score : scores) {
            total += score;

            if (score >= 70) {
                passedCount++;
            }

            if (score > highestScore) {
                highestScore = score;
            }

            System.out.println("Score: " + score);
            System.out.println("Grade: " + calculateGrade(score));
            System.out.println("Passed: " + isPassed(score));
            System.out.println();
        }

        double average = (double) total / scores.length;

        System.out.println("Total score: " + total);
        System.out.println("Average score: " + average);
        System.out.println("Passed students: " + passedCount);
        System.out.println("Highest score: " + highestScore);
    }

    public static String calculateGrade(int score) {
        if (score >= 90) {
            return "A";
        }

        if (score >= 80) {
            return "B";
        }

        if (score >= 70) {
            return "C";
        }

        if (score >= 60) {
            return "D";
        }

        return "F";
    }

    public static boolean isPassed(int score) {
        return score >= 70;
    }
}
