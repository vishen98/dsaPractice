package com.dsaJava.StringQuestions;
/*Find the minimum substring from a String s which present all characters from String t.
*
*  s = "aebdecbcba"
*  t = "abcc"
* Ans = 5 window is cbcba
*
*  s = "ADOBECODEBANC"
*  t = "ABC"
*  Ans = 4 window is BANC
*
* */


public class SlidingWindow {
    public static void main(String[] args) {
        String s = "ADOBECODEBANC";//"aebdecbcba"; //
        String t = "ABC"; //"abcc"; //
        System.out.println(SlidingWindow.minWindow(s,t));
    }

    public static String minWindow(String s, String t){
        int[] mapS = new int[256];
        int[] mapT = new int[256];

        for(char ch : t.toCharArray()){
            mapT[ch]++;
        }

        int left = 0, right = 0, minLen = Integer.MAX_VALUE, minStart = 0;

        for(; right < s.length(); right++) {
            mapS[s.charAt(right)]++;


            while (contains(mapS, mapT)) {
                if (right - left + 1 < minLen) {
                    minLen = right - left + 1;
                    minStart = left;
                }
                mapS[s.charAt(left++)]--;
            }
        }
        return minLen == Integer.MAX_VALUE ? "" : s.substring(minStart,minStart+minLen);

    }

    public static boolean contains (int[] mapS, int[] mapT){
        for (int i = 0; i < 256; i++) {
            if(mapT[i] > mapS[i]){
                return false;
            }
        }
        return true;
    }
}


/// Most Optimized approach
class Solution {
    public String minWindow(String s, String t) {
        int required=t.length();
        int[] freq=new int[128];
        for(char c:t.toCharArray()){
            freq[c]++;
        }
        int n=s.length();
        int left=0,start=0;
        int min=Integer.MAX_VALUE;
        for(int right=0;right<n;right++){
            char c=s.charAt(right);
            if(freq[c]>0){
                required--;
            }
            freq[c]--;
            while(required==0){
                if(right-left+1<min){
                    min=right-left+1;
                    start=left;
                }
                char l=s.charAt(left);
                freq[l]++;
                if(freq[l]>0){
                    required++;
                }
                left++;
            }
        }
        if(min==Integer.MAX_VALUE){
            return "";
        }
        return s.substring(start,start+min);

    }
}

