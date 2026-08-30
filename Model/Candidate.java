package Model;

public class Candidate {
    String id;
    String name;
    int score;
    Election e;

    public Candidate (String id, String name, Election e) {
        this.id = id;
        this.name = name;
        score = 0;
        this.e = e;
        this.e.addCandidate(this);
    }

    String getId() {
        return this.id;
    }

    String getName() {
        return this.name;
    }

    void addScore(int n) {
        this.score += n;
    }

    int getScore() {
        return this.score;
    }
}
