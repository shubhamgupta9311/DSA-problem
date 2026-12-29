class Solution {

    private boolean isVowel(char c) {
        return c == 'a' || c == 'e' || c == 'i' || c == 'o' || c == 'u';
    }

    public int[] vowelStrings(String[] words, int[][] queries) {

        //create a prefix sum
        int n = words.length;
        int[] prefix = new int[n];

        for (int i = 0; i < n; i++) {
            String w = words[i];
            int isValid = 0;
            if (isVowel(w.charAt(0)) && isVowel(w.charAt(w.length() - 1))) {
                isValid = 1;
            }

            if (i == 0) {
                prefix[0] = isValid;
            } else {
                prefix[i] = prefix[i - 1] + isValid;
            }

        }

        //answer to each query
        int answer[] = new int[queries.length];

        for (int i = 0; i < queries.length; i++) {
            int l = queries[i][0];
            int r = queries[i][1];

            if (l == 0) {
                answer[i] = prefix[r];
            }

            else {

                answer[i] = prefix[r] - prefix[l - 1];
            }

        }

        return answer;

    }
}