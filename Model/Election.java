package Model;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class Election {

    public enum Status {
        CLOSE, OPEN
    }

    String id;
    String title;
    Status status;
    int[] ranking_points = {3, 2, 1};
    int duplicate_pattern_threshold = 3;
    List<Candidate> candidatesList;
    List<Ballot> allBallot;
    List<Voter> voterList;
    List<List<String>> duplicatedPattern;
    List<String[]> acceptedTempVotes;

    public Election (String id, String title) {
        this.id = id;
        this.title = title;
        status = Status.OPEN;
        this.candidatesList = new ArrayList<>();
        this.allBallot = new ArrayList<>();
        this.voterList = new ArrayList<>();
    }

    void showCandidatesList() {
        System.out.println("\n*** Candidates List ***");
        for (Candidate c : candidatesList) {
            System.out.printf("%s : %s\n", c.getId(), c.getName());
        }
    }

    public Candidate getCandiateById(String id) {
        for (Candidate candidate : this.candidatesList) {
            if (candidate.getId().equals(id)) return candidate;
        }
        return null;
    }

    public Voter getVoterById(String id) {
        for (Voter voter : this.voterList) {
            if (voter.getId().equals(id)) return voter;
        }
        return null;
    }

    void addVoter(Voter v) {
        this.voterList.add(v);
    }
    void addCandidate(Candidate c) {
        this.candidatesList.add(c);
    }

    void addBallot(Ballot b) {
        this.allBallot.add(b);
    }

    public Status getStatus() {
        return this.status;
    }

    public void setStatus(Status s) {
        this.status = s;
    }

    void sumTempVotes() {
        for (String[] votes : acceptedTempVotes) {
            for (int i = 0; i < votes.length; i++) {
                getCandiateById(votes[i]).addScore(ranking_points[i]);
            }
        }
        System.out.println("Temporary Score");
        for (Candidate c : candidatesList) {
            System.out.printf("%s=%d\n",c.getId(), c.getScore());
        }
    }

    void sumDupVotes() {
        for (List<String> votes : duplicatedPattern) {
            for (int i = 0; i < votes.size(); i++) {
                getCandiateById(votes.get(i)).addScore(ranking_points[i]);
            }
        }
    }

    void showElectionResult() {
        System.out.println("Final Score");
        for (Candidate c : candidatesList) {
            System.out.printf("%s=%d\n",c.getId(), c.getScore());
        }
    }

    void checkDuplicatePatterns() {
        ArrayList<String[]> allVotes = new ArrayList<>();
        for (Ballot v : this.allBallot) {
            allVotes.add(v.getVotes());
        }
        List<List<String>> duplicatedPattern = new ArrayList<>();
        Map<List<String>, Integer> voteCounts = new HashMap<>();

        for (String[] vote : allVotes) {
            List<String> voteList = Arrays.asList(vote);
            voteCounts.put(voteList, voteCounts.getOrDefault(voteList, 0) + 1);
        }
        for (String[] vote : allVotes) {
            List<String> voteList = Arrays.asList(vote);
            int count = voteCounts.get(voteList);
            if (count >= duplicate_pattern_threshold) {
                duplicatedPattern.add(voteList);
            } else {
                acceptedTempVotes.add(vote) ;
            }
        }
    }
}
