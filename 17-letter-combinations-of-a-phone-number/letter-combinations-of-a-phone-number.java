
class Solution {

    public void compute(String s, HashMap<Character, String> m,
                        String digits, List<String> ans, int index) {

        if(index == digits.length()) {
            ans.add(s);
            return;
        }

        String letters = m.get(digits.charAt(index));

        for(int i = 0; i < letters.length(); i++) {

            char c = letters.charAt(i);

            compute(s + c, m, digits, ans, index + 1);
        }
    }

    public List<String> letterCombinations(String digits) {

        HashMap<Character, String> m = new HashMap<>();

        m.put('2', "abc");
        m.put('3', "def");
        m.put('4', "ghi");
        m.put('5', "jkl");
        m.put('6', "mno");
        m.put('7', "pqrs");
        m.put('8', "tuv");
        m.put('9', "wxyz");

        List<String> ans = new ArrayList<>();

        if(digits.length() == 0) {
            return ans;
        }

        compute("", m, digits, ans, 0);

        return ans;
    }
}
