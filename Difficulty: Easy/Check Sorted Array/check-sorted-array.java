class Solution {
    public boolean isSorted(int[] arr) {
        // code here
        if(arr.length==1) return true;
        for(int i=1;i<arr.length-1;i++){
            if(arr[i]<arr[i-1]){
            return false;
            }
        //     else {
        //     return false;
        // }
        }
        return true;
    
    }
}
