
class Solution {
    public String decryptMessage(String s) {
       

        int n = s.length();
        StringBuilder sb = new StringBuilder();
        StringBuilder ans = new StringBuilder();

        for (int i = 0; i <= n; i++) {
            if (i == n || s.charAt(i) == ' ') {
                int hash = sb.lastIndexOf("#");
                int num = Integer.parseInt(sb.substring(hash + 1));
                sb.delete(hash, sb.length());
                for (int j = 0; j < sb.length(); j++) {
                    char result = (char) ('a' +
                        Math.floorMod(sb.charAt(j) - 'a' - num, 26));
                    ans.append(result);
                }

                if (i < n) ans.append(' ');

                sb.setLength(0);
            }
            else {
                sb.append(s.charAt(i));
            }
        }

        return ans.toString();
    }
}
