class Solution {

    private static final Map<Character, char[]> dict;
    static {
        dict = Map.of('2', new char[] {'a', 'b', 'c'}, 
                      '3', new char[] {'d', 'e', 'f'}, 
                      '4', new char[] {'g', 'h', 'i'}, 
                      '5', new char[] {'j', 'k', 'l'}, 
                      '6', new char[] {'m', 'n', 'o'}, 
                      '7', new char[] {'p', 'q', 'r', 's'}, 
                      '8', new char[] {'t', 'u', 'v'}, 
                      '9', new char[] {'w', 'x', 'y', 'z'});
    }

    public List<String> letterCombinations(String digits) {
        List<String> result = new ArrayList<>();
        if (digits == null || digits.length() == 0) {
            return result;
        }

        backtracking(digits, 0, result, new StringBuilder());
        
        return result;
    }

    private void backtracking(String digits, int start, List<String> result, StringBuilder path) {
        if (start == digits.length()) {
            result.add(path.toString());
            return;
        }

        char digit = digits.charAt(start);
        char[] letters = dict.get(digit);
        for (char letter: letters) {
            path.append(letter);
            backtracking(digits, start + 1, result, path);
            path.deleteCharAt(path.length() - 1);
        }
    }

}
