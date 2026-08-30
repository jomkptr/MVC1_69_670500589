package Controller;

import java.util.Scanner;

import Model.Election;
import Model.Officer;
import Model.Election.Status;
import View.ConsoleView;

public class Controller {
    ConsoleView view;
    Officer officer;
    Election election;
    Scanner sc  = new Scanner(System.in);

    public Controller(ConsoleView view, Officer officer) {
        this.view = view;
        this.officer = officer;
    }

    public void run() {
        view.initateMenu();
        System.out.print("Enter ID: ");
        String id = sc.next();
        System.out.print("Enter Name: ");
        String name = sc.next();
        election = new Election(id, name);
        while (true) {
            view.showMenuRole();
            String role = view.inputRole();
            switch (role) {
                case "1":
                    view.showMenuOfficer();
                    String choiceOfficer = view.inputOfficer();
                    switch (choiceOfficer) {
                        case "1":
                            System.out.print("Enter election status (OPEN or CLOSE):");
                            String status = sc.next();
                            officer.setElectionStatus(Status.valueOf(status));
                            break;
                        case "2":
                            if (election.getStatus() == Election.Status.CLOSE){
                                System.out.println("Do you allow the Duplicate Pattern (y/n): ");
                                String permit = sc.next();
                                if (permit.equals("y"))officer.allowPattern(true);
                            }
                            else {System.out.println("Election is still OPEN.");}
                            break;
                        case "3":
                            if (election.getStatus() == Election.Status.CLOSE){
                                officer.viewElectionSummary();
                            }
                            else {System.out.println("Election is still OPEN.");}
                            break;
                    }
                case "2":
                    System.out.println("Enter Voter ID: ");
                    String voterId = sc.next();
                    view.showMenuVoter();
                    String choiceVoter = view.inputVoter();
                    switch (choiceVoter) {
                        case "1":
                            election.getVoterById(voterId).viewCandidatesList();
                            break;
                        case "2":
                            System.out.print("Enter Ballot ID: ");
                            String ballotId = sc.next();
                            String[] votes = new String[3];
                            for (int i = 0; i < 3; i++) votes[i] = sc.next();
                            election.getVoterById(voterId).elect(ballotId, voterId, votes);
                            break;
                        case "3":
                            if (election.getStatus() == Election.Status.CLOSE){
                                election.getVoterById(voterId).viewElectionSummary();
                            }
                            else {System.out.println("Election is still OPEN.");}
                            break;
                    }
            }
        }
    }
}