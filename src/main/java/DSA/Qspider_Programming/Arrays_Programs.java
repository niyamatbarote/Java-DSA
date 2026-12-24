package DSA.Qspider_Programming;

import java.util.Arrays;
import java.util.Scanner;

public class Arrays_Programs {

    // Q)106 WAJP to Re-Arrange the element of an array all occurrence of a specified number appears 1st,
    // followed by rest of the elements in these original sequence.
    public static int[] rearrange(int[] arr , int target) {
        int n = arr.length;
        int[] ans = new int[n];
        int count = 0;

        for(int i=0; i<n; i++) {
            if (arr[i] == target) {
                count++;
            }
        }

        for(int i=0; i<count; i++) {
            ans[i] = target;
        }
        int k=count;
        for(int i=0; i<arr.length; i++) {
            if(arr[i]==target) {
                continue;
            }
            else {
                ans[count++] = arr[i];
            }
        }

        return ans;
    }

    // Q) 107 WAJP to convert String into Char Array by using .toCharArray method:
    public static char[] toCharArray1(String str) {
        char[] arr = str.toCharArray();
        return arr;
    }

    // Q) 108 WAJP to convert a String into multiple Strings &
    // store the SubString in an Array :
    // eg.---> i/p -> Welcome to Qspiders
    // o/p --> ["Welcome", "to", "Qspiders"]
    public static String[] stringToArray(String str) {
        String[] s = str.split(" ");
        return s;
    }

    // Q) 109) WAJP to reverse given String word wise :
    // i/p --> "Qspiders to Welcome"
    // o/p --> ["Welcome", "to", "Qspiders"]
    public static String [] wordWiseReverse(String str) {
        String[] s = str.split(" ");
        // Rreverse String Array Logic :
        int start = 0;
        int end = s.length-1;
        while(start<end) {
            String temp = s[start];
            s[start] = s[end];
            s[end] = temp;
            start++;
            end--;
        }
        return s;
    }

    // Q) 110 WAJP to reverse each word of given String :
    // i/p --> "Welcome to Qspiders"
    // o/p --> "sredipsq ot emoclew";
    // Helping Method to reverse a Word :
    public static String reverseWord(char[] arr) {
        int start = 0;
        int end = arr.length-1;
        while (start<end) {
            char temp = arr[start];
            arr[start] = arr[end];
            arr[end] = temp;
            start++;
            end--;
        }
        String op = new String(arr);
        return op;
    }
    public static String revSentenceWord(String str) {
        String[] s = str.split(" ");
        String res = "";
        for (int i=s.length-1; i>=0; i--) {
            String curr = s[i].toLowerCase();
            char[] arr = curr.toCharArray();
            res += reverseWord(arr) + " ";
        }
        return res;
    }



    public static void main(String[] args) {

        String str = "Welcome to Qspiders";
        System.out.println(Arrays.toString(stringToArray(str)));
        System.out.println(Arrays.toString((wordWiseReverse(str))));

        System.out.println(revSentenceWord(str));
        System.out.println("sredipsq ot emoclew");

    }
}
