package Model;

import Model.Election.Status;

public class Officer {
    String id;
    String title;
    Election e;

    public Officer(String id, String title, Election e) {
        this.id = id;
        this.title = title;
        this.e = e;
    }

    public void setElectionStatus(Election.Status s) {
        e.setStatus(s);
    }

    public void closeElection() {
        e.setStatus(Status.CLOSE);
        e.checkDuplicatePatterns();
        e.sumTempVotes();
    }

    public void allowPattern(Boolean b) {
        if (b == true) e.sumDupVotes();
    }

    public void viewElectionSummary() {
        e.showElectionResult();
    }
    
}
