class Solution {
    public int[] replaceElements(int[] arr) {

        int max = 0;
        for (int i = 0; i < arr.length; i++) {
            max = 0; //2
            for (int p = i +1; p < arr.length; p++) {
                if (max < arr[p]) max = arr[p];
            }
            arr[i] = max;
        }
        arr[arr.length -1] = -1;
        return arr;
    }
}

// [2, 4, 5, 3, 1, 2] 
// []

// int max = 0;
// for (p = i + 1; p < arr.length -1; p++) {
//      if (max < arr[p]) {
//          max = arr[p];
//      }
// }
// arr[i] = max;
//