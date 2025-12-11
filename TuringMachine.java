package turingmachine;

import java.util.*;

public class TuringMachine {

    private String[] states;
    private char[] alphabet;
    private String[][] transitions;
    private String startState;
    private String acceptState;
    private String currentState;

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        TuringMachine machine = new TuringMachine();
        
        // Get states
        System.out.print("Enter number of states: ");
        machine.states = getStates(scanner);

        // Get alphabet symbols
        System.out.print("Enter number of alphabet symbols: ");
        machine.alphabet = getAlphabet(scanner);

        // Get transitions
        System.out.print("Enter number of transitions: ");
        machine.transitions = getTransitions(scanner);

        // Get start and accept states
        System.out.print("Enter start state: ");
        machine.startState = scanner.next();
        System.out.print("Enter accept state: ");
        machine.acceptState = scanner.next();
        machine.currentState = machine.startState;

        // Get input string
        System.out.print("Enter input string: ");
        String input = scanner.next();

        // Run the Turing Machine
        machine.run(input);
    }

    private static String[] getStates(Scanner scanner) {
        int numStates = scanner.nextInt();
        String[] states = new String[numStates];
        for (int i = 0; i < numStates; i++) {
            System.out.print("Enter state " + (i + 1) + ": ");
            states[i] = scanner.next();
        }
        return states;
    }

    private static char[] getAlphabet(Scanner scanner) {
        int numSymbols = scanner.nextInt();
        char[] alphabet = new char[numSymbols];
        for (int i = 0; i < numSymbols; i++) {
            System.out.print("Enter symbol " + (i + 1) + ": ");
            alphabet[i] = scanner.next().charAt(0);
        }
        return alphabet;
    }

    private static String[][] getTransitions(Scanner scanner) {
        int numTransitions = scanner.nextInt();
        scanner.nextLine(); // Consume newline
        String[][] transitions = new String[numTransitions][5];
        for (int i = 0; i < numTransitions; i++) {
            System.out.print("Enter transition " + (i + 1) + " (state, symbol, new state, new symbol, direction): ");
            transitions[i] = scanner.nextLine().split(" ");
        }
        return transitions;
    }

    public void run(String input) {
        char[] tape = input.toCharArray();
        int head = 0;

        System.out.println("\nInitial Tape: " + Arrays.toString(tape));

        while (true) {
            boolean transitionApplied = false;

            // Try to apply a matching transition
            for (String[] transition : transitions) {
                String state = transition[0];
                char symbol = transition[1].charAt(0);
                String newState = transition[2];
                char newSymbol = transition[3].charAt(0);
                String direction = transition[4];

                if (this.currentState.equals(state) && tape[head] == symbol) {
                    System.out.println("Transition: (" + state + ", " + symbol + ") -> (" + newState + ", " + newSymbol + ", " + direction + ")");
                    
                    // Update the machine's state and tape
                    this.currentState = newState;
                    tape[head] = newSymbol;

                    // Move the tape head
                    if (direction.equals("R")) {
                        head++;
                        if (head >= tape.length) {
                            tape = Arrays.copyOf(tape, tape.length + 1);
                            tape[head] = '_';
                        }
                    } else if (direction.equals("L")) {
                        head--;
                        if (head < 0) {
                            System.out.println("Head moved out of bounds. Reject.");
                            return;
                        }
                    }

                    transitionApplied = true;
                    break;
                }
            }

            if (!transitionApplied) {
                System.out.println("No valid transition found. Input rejected.");
                return;
            }

            if (this.currentState.equals(acceptState)) {
                System.out.println("Accepted!");
                return;
            }
        }
    }
}
