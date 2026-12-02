class Solution {

    
    public int[] replaceElements(int[] arr) {
        int max = -1;
        int indexOneStepAhead = arr.length - 2;
        for(int i = arr.length - 1 ; i >= 0 ; i--) {
            int current = arr[i];
            arr[i] = max;
            max = Math.max(max,current);
        }

        return arr;

}

}