public class MaxConsecutiveOnes{

    public static void main(String[] args){
        
    }

    public int findMaxConsecutiveOnes(int[] arr) {
        int max = 0;
        int curr = 0;
        int n = arr.length;

        for (int i = 0; i < n; i++) {
            if (arr[i] == 1) {
                curr++;
                max = Math.max(max, curr);
            }
            else if(arr[i] == 0){
                curr = 0;
            }
        }
        return max;
    }
}