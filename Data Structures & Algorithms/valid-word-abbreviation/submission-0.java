class Solution {
    public boolean validWordAbbreviation(String word, String abbr) {
        int i = 0;
        int j = 0;

        while (i < word.length() && j < abbr.length()) {
            char a_c = abbr.charAt(j);

            if (Character.isDigit(a_c)) {
                if (a_c == '0') {
                    return false; // leading zero
                }

                int count = 0;

                while (j < abbr.length()
                        && Character.isDigit(abbr.charAt(j))) {
                    count = count * 10 + (abbr.charAt(j) - '0');
                    j++;
                }

                i += count;

                if (i > word.length()) {
                    return false;
                }
            } else {
                if (word.charAt(i) != a_c) {
                    return false;
                }
                i++;
                j++;
            }
        }

        return i == word.length() && j == abbr.length();
    }
}