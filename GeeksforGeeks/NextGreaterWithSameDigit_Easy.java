// https://www.geeksforgeeks.org/problems/next-greater-number-set-digits3503/1?source=explore

class Solution {
    public int findNext(int n) {
        int len = String.valueOf(n).length();
        int[] arr = new int[len];
        int i = 0;

        while (n > 0) {
            arr[i++] = n % 10;
            n /= 10;
        }

        int pivot = -1;
        for (i = 1; i < len; i++) {
            if (arr[i] < arr[i - 1]) {
                pivot = i;
                break;
            }
        }

        if (pivot == -1) return -1;

        int swapIdx = -1;
        int min = Integer.MAX_VALUE;
        for (int j = 0; j < pivot; j++) {
            if (arr[j] > arr[pivot] && arr[j] < min) {
                min = arr[j];
                swapIdx = j;
            }
        }

        int temp = arr[pivot];
        arr[pivot] = arr[swapIdx];
        arr[swapIdx] = temp;

        int left = 0, right = pivot - 1;
        while (left < right) {
            int t = arr[left];
            arr[left] = arr[right];
            arr[right] = t;
            left++;
            right--;
        }

        long num = 0;
        for (i = len - 1; i >= 0; i--) {
            num = num * 10 + arr[i];
        }

        return (num > Integer.MAX_VALUE) ? -1 : (int) num;
    }
}
