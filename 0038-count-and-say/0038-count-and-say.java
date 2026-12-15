class Solution {
    public String countAndSay(int n) {
        String ans ="1";
        for (int k=1; k<n;k++) {
            String temp="";

            for (int i=0;i<ans.length();i++) {
                char ch=ans.charAt(i);
                int equal=1;

                while (i <ans.length()-1 && ans.charAt(i) == ans.charAt(i + 1)) {
                    equal++;
                    i++;
                }

                temp += equal;
                temp += ch;
            }

            ans = temp;
        }

        return ans;
    }
}