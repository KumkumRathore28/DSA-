import java.util.*;

class FreqStack {

    HashMap<Integer, Integer> frequency;
    HashMap<Integer, Stack<Integer>> group;
    int maxFrequency;

    public FreqStack() {
        frequency = new HashMap<>();
        group = new HashMap<>();
        maxFrequency = 0;
    }

    public void push(int val) {

        int freq = frequency.getOrDefault(val, 0) + 1;
        frequency.put(val, freq);

        maxFrequency = Math.max(maxFrequency, freq);

        group.putIfAbsent(freq, new Stack<>());
        group.get(freq).push(val);
    }

    public int pop() {

        Stack<Integer> stack = group.get(maxFrequency);

        int val = stack.pop();

        frequency.put(val, frequency.get(val) - 1);

        if (stack.isEmpty()) {
            maxFrequency--;
        }

        return val;
    }
}
