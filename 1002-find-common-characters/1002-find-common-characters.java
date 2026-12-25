 class Solution {
    public List<String> commonChars(String[] words) {

        List<String> res = new ArrayList<>();

        StringBuilder sb = new StringBuilder(words[0]);

        StringBuilder[] arr = new StringBuilder[words.length];

        for (int i = 1; i < words.length; i++) {
            arr[i] = new StringBuilder(words[i]);
        }

        for (int i = 0; i < sb.length(); i++) {

            char ch = sb.charAt(i);
            boolean found = true;

            for (int j = 1; j < words.length; j++) {

                int index = arr[j].indexOf(String.valueOf(ch));

                if (index == -1) {
                    found = false;
                    break;
                }

                arr[j].deleteCharAt(index);
            }

            if (found) {
                res.add(String.valueOf(ch));
            }
        }

        return res;
    }
}