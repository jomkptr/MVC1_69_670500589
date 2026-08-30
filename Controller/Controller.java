package Controller;

import java.util.Scanner;

import Model.Election;
import View.ConsoleView;

public class Controller {
    ConsoleView view;
    Scanner sc  = new Scanner(System.in);

    public Controller(ConsoleView view) {
        this.view = view;
        
    }

    public void run() {
        while(true) {
            view.showMenuRole();
            String role = view.inputRole();
            switch (role) {
                case "1":
                    view.showMenuOfficer();
                    String officerAction = view.inputRole();
                    switch (officerAction) {
                        case "1":
                            System.out.print("\nEnter Election ID: ");
                            String id = sc.next();
                            System.out.print("\nEnter Election Name: ");
                            String name = sc.next();
                            Election election = new Election(id, name);
                            break;
                        case "2":
                            // Handle Close Election action
                            break;
                        case "3":
                            System.out.println("Exiting Officer Menu...");
                            break;
                        default:
                            System.out.println("Invalid choice. Please try again.");
                    }
                    break;
                case "2":
                    // Handle Voter role
                    break;
                case "3":
                    System.out.println("Exiting...");
                    return;
                default:
                    System.out.println("Invalid choice. Please try again.");
            }
        }
    }
}
