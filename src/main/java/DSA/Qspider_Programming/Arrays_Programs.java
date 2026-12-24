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

    public static void main(String[] args) {
        int[] arr = {1,3,8,6,4,8,6,8};
        // Result : [8,8,8,1,3,6,4,6]

        System.out.println(Arrays.toString(rearrange(arr,8)));
    }
}
