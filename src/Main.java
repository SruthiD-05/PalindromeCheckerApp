import java.util.*;

class UsernameChecker {

    private HashMap<String, Integer> usernames = new HashMap<>();
    private HashMap<String, Integer> attempts = new HashMap<>();

    public void addUser(String username, int id) {
        usernames.put(username, id);
    }

    public boolean checkAvailability(String username) {

        attempts.put(username, attempts.getOrDefault(username, 0) + 1);

        if (usernames.containsKey(username))
            return false;

        return true;
    }

    public List<String> suggestAlternatives(String username) {

        List<String> suggestions = new ArrayList<>();

        suggestions.add(username + "1");
        suggestions.add(username + "2");
        suggestions.add(username.replace('_', '.'));

        return suggestions;
    }

    public String getMostAttempted() {

        String maxUser = "";
        int maxCount = 0;

        for (Map.Entry<String, Integer> entry : attempts.entrySet()) {

            if (entry.getValue() > maxCount) {
                maxCount = entry.getValue();
                maxUser = entry.getKey();
            }
        }

        return maxUser;
    }
}

public class Main {

    public static void main(String[] args) {

        UsernameChecker system = new UsernameChecker();

        system.addUser("john_doe", 101);

        System.out.println("Check john_doe: " + system.checkAvailability("john_doe"));
        System.out.println("Check jane_smith: " + system.checkAvailability("jane_smith"));

        List<String> suggestions = system.suggestAlternatives("john_doe");

        System.out.print("Suggestions: ");
        for (String s : suggestions)
            System.out.print(s + " ");

        System.out.println();

        System.out.println("Most Attempted: " + system.getMostAttempted());
    }
}