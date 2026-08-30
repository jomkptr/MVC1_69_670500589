package Model;

public class Ballot {
    String id;
    String voter_id;
    String[] ranking = new String[3];

    public Ballot (String id, String voter_id, String[] ranking) {
        this.id = id;
    }

    String[] getVotes() {
        return this.ranking;
    }
}
