package Leetcode_Problems;

class Question_14 {
    public String longestCommonPrefix(String[] stars) {
        String prefix = stars[0];
        for(int i = 1; i < stars.length; i++){
            while(stars[i].indexOf(prefix) != 0){
                prefix = prefix.substring(0, prefix.length() - 1);
            }
        }
        return prefix;
    }
}
