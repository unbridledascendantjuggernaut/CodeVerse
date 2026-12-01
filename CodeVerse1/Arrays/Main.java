import java.util.ArrayList;

class Main {

    // 59.) Search in a unsorted array

    // https://www.geeksforgeeks.org/problems/search-an-element-in-an-array-1587115621/1

    // Remember 19/11/2026 se:
    public static int search(int arr[], int x) {

        // code here
        for (int i = 0; i < arr.length; i++) {
            if (arr[i] == x) {
                return i;
            }
        }
        return -1; // 1.)
    }

    // always think as all cases:
    // That means in these .., think while coding yaar Amit bacha mera babu ki

    // 1.) think not exist then for
    // as draft case/ as last usage like return -1:

    // for int = -1;

    // 60.) Find the difference between maximum and minimum element of array
    // https://www.geeksforgeeks.org/problems/find-minimum-and-maximum-element-in-an-array4428/1

    public ArrayList<Integer> getMinMax(int[] arr) {
        // code Here
        int max = Integer.MIN_VALUE;
        int min = Integer.MAX_VALUE;
        ArrayList<Integer> ans = new ArrayList<>();

        for (int i = 0; i < arr.length; i++) {
            int ele = arr[i];

            // from my side taking a more imp point:
            // 1.) always try to take three cases everywhere:
            // 1.) -> a.) if case (for agar)
            // 1.) -> b.) else if (ya agar)
            // 1.) -> c.) else (nahi toh for the &empty input by: mostly by default)!
            min = Math.min(min, ele);

            max = Math.max(max, ele);
        }
        // add array element in ArrayList after an for_loop/iteration then,
        ans.add(min);
        ans.add(max);

        return ans;
    }

    // 61). Add two arrays
    // https://www.geeksforgeeks.org/problems/add-two-numbers-represented-by-two-arrays2408/1

    public ArrayList<Integer> addArrays(int[] arr1, int[] arr2) {

        ArrayList<Integer> res = new ArrayList<>();

        int i = arr1.length - 1;
        int j = arr2.length - 1;

        int carry = 0;

        while (i >= 0 || j >= 0 || carry > 0) {

            int sum = carry;

            if (i >= 0)
                sum += arr1[i--];

            if (j >= 0)
                sum += arr2[j--];

            res.add(0, sum % 10);

            carry = sum / 10;
        }

        return res;
    }

    // Reverse an array
    // https://www.geeksforgeeks.org/problems/reverse-an-array/1

    class Solution {
        public void reverseArray(int arr[]) {
            // code here

            // 1.) using original loop mein arr.length not initialize a n,
            // 2.) using a temp value for swap value.

            int n = arr.length;
            for (int i = 0; i < n / 2; i++) {
                int ele = 0;

                ele = arr[i];
                arr[i] = arr[n - i - 1];
                arr[n - i - 1] = ele;
            }
        }
    }

    // a easy way to reverse an array.


        public static void swap(int[] arr, int left, int right) {
            int temp = arr[left];
            arr[left] = arr[right];
            arr[right] = temp;
        }

        public static void reverse(int[] arr, int left, int right) {

            while (left < right) {
                swap(arr, left, right);
                left++;
                right--;
            }
        }

        // Rotate an Array
        // https://leetcode.com/problems/rotate-array/description/

        public void rotate(int[] arr, int k) {
            int n = arr.length;
            // using recursion:

            k = k % n;

            if (k < 0) {
                k = k + n;
            }

            reverse(arr, 0, n - 1);
            reverse(arr, 0, k - 1);
            reverse(arr, k, n - 1);
        } // not completed yet:




// 72.) Find floor value of a given target
// https://www.geeksforgeeks.org/problems/floor-in-a-sorted-array-1587115620/1

public static 

















    public static void main(String[] args) {
        int[] arr = { 1, 2, 3, 4 };
        // arr = {1, 2, 3, 4};
        // int res1 = search(arr, 3);

        // System.out.println(res1);

    }
}

// faces error:
// 1.) Does not call from a main means static method to a non-static method.