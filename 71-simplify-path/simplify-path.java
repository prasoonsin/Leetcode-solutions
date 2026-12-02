class Solution {
    public String simplifyPath(String path) {

        String[] parts = path.split("/");
        String[] stack = new String[parts.length];

        int top = -1;

        for (String part : parts) {

            if (part.equals("") || part.equals(".")) {
                continue;
            }

            else if (part.equals("..")) {
                if (top >= 0) {
                    top--;
                }
            }

            else {
                stack[++top] = part;
            }
        }

        StringBuilder result = new StringBuilder();

        for (int i = 0; i <= top; i++) {
            result.append("/").append(stack[i]);
        }

        return result.length() == 0 ? "/" : result.toString();
    }
}