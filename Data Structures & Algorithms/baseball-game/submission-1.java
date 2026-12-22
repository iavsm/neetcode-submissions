class Solution {
    public int calPoints(String[] operations) {

        String[] baseballRecord = new String[operations.length];
        int peak = 0;
        int sum = 0;

       for(int i = 0 ; i < operations.length; i++) {
            if(operations[i].equals("+")) {
                if(i > 1) {
                    int temp = Integer.parseInt(baseballRecord[peak - 2]) + Integer.parseInt(baseballRecord[peak - 1]);
                    baseballRecord[peak] = String.valueOf(temp);
                    peak++;
                    sum = sum + temp;
                } else {
                    int temp = Integer.parseInt(baseballRecord[peak - 1]);
                    baseballRecord[peak] = String.valueOf(temp);
                    peak++;
                    sum = sum + temp;
                }
            
            } else if(operations[i].equals("D")) {
                int temp = 2 * Integer.parseInt(baseballRecord[peak - 1]);
                baseballRecord[peak] = String.valueOf(temp);
                peak++;
                sum = sum + temp;
            
            }  else if(operations[i].equals("C")) {
                int temp = Integer.parseInt(baseballRecord[peak - 1]);
                peak--;
                sum = sum - temp;
            } else {
                int temp = Integer.parseInt(operations[i]);
                baseballRecord[peak] = String.valueOf(temp);
                peak++;
                sum = sum + temp;
            }
       }
        
        return sum;
    }
}