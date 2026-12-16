public class duplicatecharacter {
    public static void main(String[] args) {
        String s = "programming";
        int[] arr = new int[26];
        for (int i = 0; i < s.length(); i++) {
            char ch = s.charAt(i);
            arr[ch - 'a']++;
        }
        for (int i = 0; i < 26; i++) {
            if (arr[i] > 1) {
                System.out.println((char)(i + 'a') + " = " + arr[i]);
            }
        }
    }
}

