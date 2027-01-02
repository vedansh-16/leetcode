class Solution {
    public List<List<Integer>> fourSum(int[] nums, int target) {
        Arrays.sort(nums);
        int n = nums.length;

        List<List<Integer>> res = new ArrayList<>();

        for(int i=0;i<n-3;i++){
            if(i>0 && nums[i]==nums[i-1]){
                continue;
            }

            for(int j=n-1;j>i+2;j--){

                if(j<n-1 && nums[j]==nums[j+1]){
                    continue;
                }
                int a = i+1;
                int b = j-1;

                while(a<b){
                    long sum = (long) nums[i] + nums[j] + nums[a] + nums[b];

                    if(sum>target){
                        b--;
                    }else if(sum<target){
                        a++;
                    }else{
                        res.add(Arrays.asList(nums[i],nums[a],nums[b],nums[j]));
                        a++;
                        b--;

                        while(a<b && nums[a]==nums[a-1]){
                            a++;
                        }
                        while(a<b && nums[b]==nums[b+1]){
                            b--;
                        }
                    }
                }
            }
        }
        
        return res;
    }
}