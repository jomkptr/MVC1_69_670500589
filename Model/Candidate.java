package Model;

public class Candidate {
    String id;
    String name;
    int score;

    public Candidate (String id, String name, int score) {
        this.id = id;
        this.name = name;
        score = 0;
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
