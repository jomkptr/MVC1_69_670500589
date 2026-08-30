import Controller.Controller;
import Model.*;
import View.ConsoleView;

public class Main {
    public static void main(String[] args) {
        Election e1 = new Election("E01", "การเลือกตั้งประธานชมรมโปร่งใสจริง ๆ นะ");
        Officer o1 = new Officer("o01", "กรรมการผู้ไม่เปิดโพย", e1);

        Candidate c1 = new Candidate("C01", "Null Pointer", e1);
        Candidate c2 = new Candidate("C02", "Merge Conflict", e1);
        Candidate c3 = new Candidate("C03", "Works on My Machine", e1);
        Candidate c4 = new Candidate("C04", "404 Policy Not Found", e1);
        Candidate c5 = new Candidate("C05", "Ctrl+Z Nation", e1);

        Voter v1 = new Voter("V01", "โพยอยู่ไหน", e1);
        Voter v2 = new Voter("V02", "บังเอิญเหมือนกัน", e1);
        Voter v3 = new Voter("V03", "เลือกเองจริง ๆ", e1);
        Voter v4 = new Voter("V04", "ใจตรงกันเฉย ๆ", e1);
        Voter v5 = new Voter("V05", "ขอดูอีกที", e1);
        Voter v6 = new Voter("V06", "บัตรสุดท้าย", e1);
        Voter v7 = new Voter("V07", "ไม่ได้อยู่กลุ่มไลน์", e1);

        ConsoleView console = new ConsoleView();
        Controller controller = new Controller(console, o1, e1);
        controller.run();
    }
}