package com.dsaJava.StringQuestions;


import java.util.*;

public class StringQuestions {


    public static void main(String[] args) {
        String permutationS1 = "bca";
        String permutationS2 = "eidbacooo";
        String[] strs = {"eat","tea","tan","ate","nat","bat"};
        String[] stringArr1 = {"flower","flow","flight"};
        String[] stringArr2 = {"dog","racecar","car"};
        System.out.println(longestCommonPrefix(stringArr1));
        System.out.println(groupAnagram(strs));
        System.out.println(checkInclusion(permutationS1, permutationS2));
        //Repeated Characters in a string
        String str1 = "aaabbcddadddeeeefff";
        System.out.println(compressedStringII(str1));
        System.out.println(compressedStringI(str1));
        String removeOStr = "daabcbaabcbc";
        String targetStr = "abc";
        removeOccurence(removeOStr,targetStr);
        String st = "anagram";
        String ts = "nagaram";
        String sen = "A quick brown fox jumps right over the lazy Doggy";

        System.out.println(reverseWordsInStringAtPlace(sen));

        System.out.println(isAnagram(st, ts) + " Anagram");
        String s = "abcdefghia";
        String str = "1A man, a plan, a canal: Panama1";
        System.out.println(isPalindrome(str) + " Palindrome");
        if (StringQuestions.repeatedStringOrNot(s)) {
            System.out.println("Does not contains repeated String");
        } else System.out.println("Contains repeated string");

    }

    //Repeated Characters in a string

    public static boolean repeatedStringOrNot(String str) {

        char[] ch = str.toCharArray();
        Set<Character> set = new HashSet<>();
        for (char chr : ch) {
            if (set.add(chr)) {
                System.out.println("character: " + chr);
            } else {
                return false;
            }
        }
        return true;
    }

    //Repeated Characters in a string

    //Minimum substring that contains all the Characters from the target string.
    public static String minWindow(String s, String t) {
        int[] mapS = new int[256];
        int[] mapT = new int[256];

        for (char ch : t.toCharArray()) {
            mapT[ch]++;
        }

        int left = 0, right = 0, minLen = Integer.MAX_VALUE, minStart = 0;

        for (; right < s.length(); right++) {
            mapS[s.charAt(right)]++;


            while (contains(mapS, mapT)) {
                if (right - left + 1 < minLen) {
                    minLen = right - left + 1;
                    minStart = left;
                }
                mapS[s.charAt(left++)]--;
            }
        }
        return minLen == Integer.MAX_VALUE ? "" : s.substring(minStart, minStart + minLen);

    }

    public static boolean contains(int[] mapS, int[] mapT) {
        for (int i = 0; i < 256; i++) {
            if (mapT[i] > mapS[i]) {
                return false;
            }
        }
        return true;
    }


    // Valid Palindrome
    public static boolean isPalindrome(String s) {
        //BRUTE FORCE APPROACH
       /* StringBuilder cleaned = new StringBuilder();

        for(char ch : s.toCharArray()){
            if(Character.isLetterOrDigit(ch)){
                cleaned.append(Character.toLowerCase(ch));
            }
        }
        String oc = cleaned.toString();
        String rc = cleaned.reverse().toString();
        return oc.equals(rc);*/
        // OPTIMIZED APPROACH

        int left = 0, right = s.length() - 1;

        while (left < right) {

            if (!Character.isLetterOrDigit(s.charAt(left))) {
                left++;
            } else if (!Character.isLetterOrDigit(s.charAt(right))) {
                right--;
            } else {
                if (Character.toLowerCase(s.charAt(left)) != Character.toLowerCase(s.charAt(right))) {
                    return false;
                }
                left++;
                right--;
            }

        }

        return true;
    }
    // Valid Palindrome


    //Valid Anagram
    public static boolean isAnagram(String s, String t) {
        //MY APPROACH
        /*if(s.length() != t.length()) return false;

        HashMap<Character, Integer> hm = new HashMap<>();
        for(char c : s.toCharArray()){
            hm.put(c, hm.getOrDefault(c,0)+1);
        }
        for(char c : t.toCharArray()){
            hm.put(c, hm.getOrDefault(c,0)-1);
        }
        if(hm.values().stream().anyMatch(v -> v != 0)){
            return false;
        }
        return true;*/
        //BRUTE FORCE APPROACH
        /*if(s.length() != t.length()) return false;

        char[] sArray = s.toCharArray();
        char[] tArray = t.toCharArray();

        Arrays.sort(sArray);
        Arrays.sort(tArray);

        return Arrays.equals(sArray,tArray);*/

        //OPTIMIZED APPROACH
        if (s.length() != t.length()) return false;

        int[] ch = new int[26];

        for (int i = 0; i < s.length(); i++) {
            ch[s.charAt(i) - 'a']++; // ch[us]++ karo 0 -> s.charAt[i] - 'a' -> a - 'a' -> 97 -97 -> 0 ---> char[0]++;
            ch[t.charAt(i) - 'a']--;
        }

        for (int count : ch) {
            if (count != 0) return false;
        }

        return true;
    }
    //Valid Anagram

    //Reverse words in String III -reverse the words only spaces and words should at same position like before
/*1. str[] wordsArray= s.split("")
2. new SB result
3. for(0 -> <wordsArray.length)
    words new SB (wordsArray[i])
    result.append(words.reverse())
    if(i < wordsArraay.length-1){
    result.append(" ")}}
    return result.toString();
 */

    public static String reverseWordsInStringAtPlace(String s) {
        //BRUTEFORCE APPROACH
        /*String[] strArray = s.split(" ");
        StringBuilder result = new StringBuilder();

        for (int i = 0; i < strArray.length; i++) {
            StringBuilder word = new StringBuilder(strArray[i]);
            result.append(word.reverse());

            //add space after every word till last word
            if(i < strArray.length-1){
                result.append(" ");
            }
        }
        return result.toString();*/

        //OPTIMIZED SOLUTION
        char[] chars = s.toCharArray();
        int start = 0;
        for (int end = 0; end < chars.length; end++) {

            if (end == chars.length || end == ' ') {
                reverseWord(chars, start, end);
                start = end + 1;
            }
        }
        return new String(chars);
    }
    private static void reverseWord(char[] chars, int left, int right) {
        while (left < right) {
            char temp = chars[left];
            chars[left] = chars[right];
            chars[right] = temp;
            left++;
            right--;
        }

    }


    //Reverse words in String III -reverse the words only spaces and words should at same position like before

    //Remove all occurences of a substring
    //BRUTE FORCE APPROACH
    /*public static String removeOccurence(String s, String ts) {


    while(s.contains(ts)){

        s= s.replaceFirst(ts,"");
    }

    return s;
    }*/

    //OPTIMIZED APPROACH
    public static String removeOccurence(String s, String part) {
        int pLength = part.length();
        StringBuilder sb = new StringBuilder();

        for (int i = 0; i < s.length() ; i++) {

            sb.append(s.charAt(i));
            if(sb.length() >= pLength){
                String tails = sb.substring(sb.length() - pLength);
                if(tails.equals(part)){
                    sb.delete(sb.length() - pLength,sb.length());
                }
            }
        }
        return sb.toString();
    }
    //Remove all occurences of a substring

    //Permutation in String
    public static boolean checkInclusion(String s1, String s2) {
//        s1= "ab"   s2 = "eidbaooo"
        int winSize = s1.length();
        int len2 = s2.length();
        int[] freqS1 = new int[26];
        for (int i = 0; i < s1.length(); i++) {
            freqS1[s1.charAt(i) - 'a']++;
        }

        for (int j = 0; j< len2; j++){
            int winIdx = 0, idx = j;
            int[] winFreq  = new int[26];
            while(winIdx < winSize && idx < len2){
                winFreq[s2.charAt(idx) - 'a']++;
                winIdx++;
                idx++;
            }
            if(isFreqSame(freqS1, winFreq)){
                return true;
            }

        }
        return false;

    }

    private static boolean isFreqSame(int[] freq1, int[] freq2) { //O(1)
        for (int i = 0; i < 26; i++) {
            if(freq1[i] != freq2[i]){
                return false;
            }
        }
        return true;
    }
    //Permutation in String

    //String Compression
 public static String compressedStringI(String str){
        //String str = "aaabbcddadddeeeefff"; // output abcdadef
     int ptr = 0;
     String s= str.charAt(ptr)+"";

     for (int i = 1; i < str.length(); i++) {
         if(str.charAt(i) != str.charAt(ptr)){
             s = s+ str.charAt(i);
             ptr++;
         }else{ptr++;}

//         a  a   a   b   b   c   d   d   a   d
//                    p   p   p   p   p   p   i
//         0  1   2   3   4   5   6   7   8   9
//                 s=abcdad


     }

     return s;
 }

    public static String compressedStringII(String str){
        //String str = "aaabbcddadddeeeefff"; // output a3b2cd2ad3e4f3
        int ptr = 0;
        int ctr=1;
        String s= str.charAt(ptr)+"";

        for (int i = 1; i < str.length(); i++) {
            if(str.charAt(i) != str.charAt(ptr)){
                if(ctr > 1){
                s = s+ ctr;}
                s = s+ str.charAt(i);
                ptr++;
                ctr=1;
            }else{ctr++;ptr++;}

            if(i == str.length() -1 && ctr > 1){
                s = s+ctr;
            }

//         a  a   a   b   b   c   d   d   a   d
//                    p   p   p   p   p   p   i
//         0  1   2   3   4   5   6   7   8   9
//                 s=abcdad


        }

        return s;
    }
    //String Compression

    //Group Anagram
    public static List<List<String>> groupAnagram(String[] strs){
        //Optimized way
        if(strs == null || strs.length ==0){
            return new ArrayList<>();
        }

        Map<String, List<String>> map = new HashMap<>();

        for(String s : strs){
            char[] charArray = s.toCharArray();
            Arrays.sort(charArray);
            String sortedArray = String.valueOf(charArray);

            if(!map.containsKey(sortedArray)){
                map.put(sortedArray, new ArrayList<>());
            }

            map.get(sortedArray).add(s);
        }
        return new ArrayList<>(map.values());
    }

    //Group Anagram

    //Longest Common Prefix
    public static String longestCommonPrefix(String[] strs) {
        if (strs.length == 0) return "";
        String prefix = strs[0];
        for(int i = 1; i<strs.length; i++){
            while(strs[i].indexOf(prefix) != 0){
                prefix = prefix.substring(0,prefix.length()-1);
            }
        }
        return prefix;
    }
    //Longest Common Prefix


}
