import java.util.*;

public class NFAcheck {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.println("Type 'exit' to quit.\n");
        // Build the NFA transition table
        // States: q0 (start), q1, q2 (accept)
        // Transitions:
        // q0 --a--> q0, q1
        // q0 --b--> q0
        // q1 --b--> q2
        // q2 --a--> q2, q2 --b--> q2  (once accepted, always stay accepted)
        Map<String, Map<Character, Set<String>>> transitions = new HashMap<>();
        // Initialize transitions
        transitions.put("q0", new HashMap<>());
        transitions.put("q1", new HashMap<>());
        transitions.put("q2", new HashMap<>());
        transitions.get("q0").put('a', new HashSet<>(Arrays.asList("q0", "q1")));
        transitions.get("q0").put('b', new HashSet<>(Arrays.asList("q0")));
        transitions.get("q1").put('a', new HashSet<>(Arrays.asList("q1"))); // optional self-loop
        transitions.get("q1").put('b', new HashSet<>(Arrays.asList("q2")));
        transitions.get("q2").put('a', new HashSet<>(Arrays.asList("q2")));
        transitions.get("q2").put('b', new HashSet<>(Arrays.asList("q2")));
        String startState = "q0";
        Set<String> acceptStates = new HashSet<>(Arrays.asList("q2"));
        while (true) {
            System.out.print("Input: ");
            String input = scanner.nextLine().trim();
            if (input.equalsIgnoreCase("exit")) {
                System.out.println("Exiting program. Goodbye!");
                break;
            }
            // Validate input
            if (!input.matches("[ab]*")) {
                System.out.println("Invalid input! Only 'a' and 'b' allowed.\n");
                continue;
            }
            boolean accepted = simulateNFA(transitions, startState, acceptStates, input);
            if (accepted)
                System.out.println("Output: Accepted\n");
            else
                System.out.println("Output: Rejected\n");
        }
        System.out.println("Language: A set of all strings made up of 'a' and 'b' that contain the substring 'ab' at least once");
        scanner.close();
    }
    // Simulate the NFA using a queue (BFS approach)
    private static boolean simulateNFA(Map<String, Map<Character, Set<String>>> transitions,
                                       String startState,
                                       Set<String> acceptStates,
                                       String input) {
        Set<String> currentStates = new HashSet<>();
        currentStates.add(startState);
        // For each character in the input
        for (char symbol : input.toCharArray()) {
            Set<String> nextStates = new HashSet<>();
            for (String state : currentStates) {
                Map<Character, Set<String>> stateTransitions = transitions.get(state);
                if (stateTransitions != null && stateTransitions.containsKey(symbol)) {
                    nextStates.addAll(stateTransitions.get(symbol));
                }
            }
            currentStates = nextStates;
        }
        // Check if any current state is an accept state
        for (String state : currentStates) {
            if (acceptStates.contains(state))
                return true;
        }
        return false;
    }
}
