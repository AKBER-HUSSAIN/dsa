// class Solution {
//     public int[] arrayChange(int[] nums, int[][] operations) {
//         HashMap<Integer, Integer> map = new HashMap<>(nums.length);
//         for(int i=0;i<nums.length;i++){
//             map.put(nums[i],i);
//         }

//         for(int[] op: operations){
//             int ov = op[0];
//             int nv = op[1];
//             int ind = map.get(ov);
//             nums[ind]=nv;
//             map.remove(ov);
//             map.put(nv,ind);
//         }

//         return nums;
//     }
// }

class Solution {
    public int[] arrayChange(int[] nums, int[][] operations) {
        
        int[] map = new int[1000005];
        for (int i = 0; i < nums.length; i++) {
            map[nums[i]] = i+1;
        }

        for (int i = 0; i < operations.length; i++) {
            int idx = map[operations[i][0]];
            nums[idx-1] = operations[i][1];
            map[nums[idx-1]] = idx;
        }

        return nums;
    }
}