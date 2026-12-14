public class ACT2AUTOMATEDQUIZGRADER {
    public static void main(String[] args) {

        // ========== PART 1: SAGOT NG TEACHER AT SAGOT NG ESTUDYANTE ==========

        // Tamang sagot para sa 10 tanong
        char[] answerKey = {'A', 'C', 'B', 'D', 'A', 'C', 'C', 'B', 'A', 'D'};

        // Sagot na isinumite ng estudyante
        char[] studentAnswers = {'A', 'B', 'B', 'D', 'C', 'C', 'C', 'B', 'A', 'A'};

        // ========== PART 2: BILANGIN ANG TAMANG SAGOT ==========

        // Bilang ng tamang sagot — simula sa 0
        int correctCount = 0;

        System.out.println("===== GRADING RESULT =====");
        // Ikumpara ang bawat sagot isa-isa
        for (int i = 0; i < answerKey.length; i++) {
            // Kung pareho ang sagot ng estudyante at tamang sagot
            if (studentAnswers[i] == answerKey[i]) {
                correctCount++; // dagdagan ang bilang ng tama
            } else {
                // Ipakita kung aling tanong ang mali
                System.out.println("Question " + (i + 1) + ": WRONG");
                System.out.println("  Your answer: " + studentAnswers[i]);
                System.out.println("  Correct answer: " + answerKey[i]);
            }
        }

        // ========== PART 3: PORSYENTO NG ISKOR ==========

        // Kunin ang porsyento — ginawang double para tama ang pagkalkula
        double scorePercentage = (double) correctCount / answerKey.length * 100;

        System.out.println("\n===== FINAL SCORE =====");
        System.out.println("Correct Answers: " + correctCount + "/" + answerKey.length);
        System.out.printf("Score: %.1f%%%n", scorePercentage);

        // ========== PART 4: PUMASA O HINDI ==========

        // 70% pataas = PUMASA, kung hindi = BUMAGSAK
        if (scorePercentage >= 70.0) {
            System.out.println("Result: PASS");
        } else {
            System.out.println("Result: FAIL");
        }
    }
}