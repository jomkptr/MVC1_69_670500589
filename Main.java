import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.HashSet;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;

import Model.Ballot;

/**
 * Main
 */
public class Main {
    public static void main(String[] args) {
        ArrayList<String[]> allVotes = new ArrayList<>();
        // for (Ballot v : this.allBallot) {
        //     allVotes.add(v.getVotes());
        // }
        allVotes.add(new String[]{"C001", "C002", "C003"});
        allVotes.add(new String[]{"C001", "C002", "C003"});
        allVotes.add(new String[]{"C001", "C002", "C003"});
        allVotes.add(new String[]{"C002", "C003", "C004"});

        System.out.println("Before Check");
        for (var i : allVotes) {
            System.out.println(Arrays.toString(i));
        }

        // Set<List<String>> seen = new HashSet<>();
        List<List<String>> duplicatedPattern = new ArrayList<>();
        Map<List<String>, Integer> voteCounts = new HashMap<>();
        List<String[]> acceptedVotes = new ArrayList<>();

        for (String[] vote : allVotes) {
            List<String> voteList = Arrays.asList(vote);
            voteCounts.put(voteList, voteCounts.getOrDefault(voteList, 0) + 1);
        }
        for (String[] vote : allVotes) {
            List<String> voteList = Arrays.asList(vote);
            int count = voteCounts.get(voteList);
            if (count >= 3) {
                duplicatedPattern.add(voteList);
            } else {
                acceptedVotes.add(vote);
            }
        }

        System.out.println("After Check Dup");
        for (List<String> item : duplicatedPattern) {
            System.out.println(item);
        }

        System.out.println("After Check All");
        for (var i : acceptedVotes) {
            System.out.println(Arrays.toString(i));
        }
    }
}