package Model;

public class Officer extends User {
    Election e;

    public Officer(String id, String name, Election e) {
        super(id, name, e);
    }

    public void setElectionStatus(Election.Status s) {
        e.setStatus(s);
        e.checkDuplicatePatterns();
    }

    public void allowPattern(Boolean b) {
        if (b == true) e.sumDupVotes();
    }

    public void viewElectionSummary() {
        e.showElectionResult();
    }
    
}
