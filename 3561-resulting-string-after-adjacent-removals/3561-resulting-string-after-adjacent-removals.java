
class Solution {
    public String resultingString(String s) {
        StringBuilder stack = new StringBuilder();

        for (char c : s.toCharArray()) {
            if (stack.length() > 0) {
                char top = stack.charAt(stack.length() - 1);

                if (Math.abs(top - c) == 1 || Math.abs(top - c) == 25) {
                    stack.deleteCharAt(stack.length() - 1);
                    continue;
                }
            }

            stack.append(c);
        }

        return stack.toString();
    }
}

