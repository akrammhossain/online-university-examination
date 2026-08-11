abstract class Exam {

    void startExam() {
        System.out.println("Exam Started...");
        System.out.println("Please complete your exam within the given time.");
    }

    abstract void evaluate();

    abstract void showResult();
}

class ProgrammingExam extends Exam {

    private int marks;

    ProgrammingExam(int marks) {
        this.marks = marks;
    }

    @Override
    void evaluate() {
        System.out.println("Evaluation: Checking correct output and test cases.");
    }

    @Override
    void showResult() {
        System.out.println("Programming Exam Result: " + marks + " marks");
    }
}

class TheoryExam extends Exam {

    private int marks;

    TheoryExam(int marks) {
        this.marks = marks;
    }

    @Override
    void evaluate() {
        System.out.println("Evaluation: Checking written answers.");
    }

    @Override
    void showResult() {
        System.out.println("Theory Exam Result: " + marks + " marks");
    }
}

class VivaExam extends Exam {

    private int marks;

    VivaExam(int marks) {
        this.marks = marks;
    }

    @Override
    void evaluate() {
        System.out.println("Evaluation: Evaluating oral performance.");
    }

    @Override
    void showResult() {
        System.out.println("Viva Exam Result: " + marks + " marks");
    }
}

public class Main {

    public static void main(String[] args) {

        Exam programming = new ProgrammingExam(85);
        Exam theory = new TheoryExam(78);
        Exam viva = new VivaExam(90);

        System.out.println("===== PROGRAMMING EXAM =====");
        programming.startExam();
        programming.evaluate();
        programming.showResult();

        System.out.println();

        System.out.println("===== THEORY EXAM =====");
        theory.startExam();
        theory.evaluate();
        theory.showResult();

        System.out.println();

        System.out.println("===== VIVA EXAM =====");
        viva.startExam();
        viva.evaluate();
        viva.showResult();
    }
}