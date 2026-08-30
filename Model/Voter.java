package Model;

import Model.Election.Status;

public class Voter extends User {
    boolean status;
    Election e;

    public Voter (String id, String name, Election e) {
        super(id, name, e);
        this.status = true;
    }

    public void elect(String ballotId, String voterId, String[] votes) {
        if (e.status == Status.OPEN) {
            if (this.status) {
                // check duplicated votes
                for (int i = 0; i < votes.length - 1; i++) {
                    for (int j = i + 1; j < votes.length; j++) {
                        if (votes[i].equals(votes[j])) System.out.println("You cannot vote the same person. Please try again.");
                    }
                }
                Ballot b = new Ballot(ballotId, voterId, votes);
                e.addBallot(b);
                this.status = false;
            }
            // already vote
            else {System.out.println("You cannot vote more.");}
        }
        else {System.out.println("The Election is now Closed.");}
    }

    String getId() {
        return this.id;
    }

    public void viewElectionSummary() {
        e.showElectionResult();
    }

    public void viewCandidatesList() {
        e.showCandidatesList();
    }
}
