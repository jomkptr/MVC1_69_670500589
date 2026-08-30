package Model;

public class User {
    String id;
    String name;
    Election e;

    public User (String id, String name, Election e) {
        this.id = id;
        this.name = name;
        this.e = e;
    }

    void viewElectionResult() {
        e.showElectionResult();
    }
}