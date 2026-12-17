package ch07.quiz;

class Report {
    void print() {
        System.out.println("[" + title() + "]");
    }

    String title() {
        return "Report";
    }
}

class NightReport extends Report {
    @Override
    String title() {
        return "Night " + super.title();
    }
}

public class SelfCallQuiz {
    public static void main(String[] args) {
        Report report = new NightReport();
        report.print();
    }
}
