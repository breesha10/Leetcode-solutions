class Solution {
    public int[] arrayChange(int[] nums, int[][] operations) {
        HashMap<Integer,Integer> map = new HashMap<>();
        int n=nums.length,m=operations.length;
        int a=0,b=0;

        for(int i=0;i<n;i++){
            map.put(nums[i],i);

        }
        for(int i=0;i<m;i++){
            if(map.containsKey(operations[i][0])){
                a=operations[i][1];
                b=map.get(operations[i][0]);
                nums[b]=a;
                map.put(a,b);
            }
        }

      return nums;  
        
    }
}