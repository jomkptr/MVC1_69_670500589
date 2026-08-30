package Model;

public class Officer extends User {
    Election e;

    public Officer(String id, String name, Election e) {
        super(id, name, e);
    }

    void setElectionStatus(Election.Status s) {
        e.setStatus(s);
        e.checkDuplicatePatterns();
    }

    void allowPattern(Boolean b) {
        e.sumDupVotes();
    }

    void electionSummary() {
        e.showElectionResult();
    }
    
}
