package View;

import java.util.Scanner;

public class ConsoleView {
    Scanner sc = new Scanner(System.in);

    public String inputRole() {
        String choice;
        do {
            System.out.print("You can enter only [1], [2] or [3].\nEnter: ");
            choice = sc.next();
        } while (!choice.equals("1") && !choice.equals("2"));
        return choice;
    }
    
    public void showMenuRole() {
        System.out.println("""
                *** Election Menu ***
                [1] Officer
                [2] Voter
                [3] Exit
                """);
    }

    public void showMenuOfficer() {
        System.out.println("""
                *** Officer Menu ***
                Please Select your action
                [1] Creat Election
                [2] Close Election 
                [2] Check Duplicate Pattern
                [3] Election Summary
                [4] Exit
                """);
    }

    public void showMenuVoter() {
        System.out.println("""
                *** Voter Menu ***
                Please Select your action
                [1] View Candidates List
                [2] Vote
                [3] Exit
                """);
    }
}
