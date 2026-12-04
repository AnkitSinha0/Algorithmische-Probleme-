class Solution {
    public int subarraySum(int[] nums, int k) {

        // O(n) HasHMap + Prefix

        HashMap<Integer, Integer> map = new HashMap<>();
        int n = nums.length;
        int cnt = 0;
        int[] prefix = new int[n];
        prefix[0] = nums[0];
        map.put(0, 1);
        for (int i = 0; i < n; i++) {
            if (i != 0) {
                prefix[i] = nums[i] + prefix[i - 1];
            }

            int preStart = prefix[i] - k;
            cnt += map.getOrDefault(preStart, 0);
            map.put(prefix[i],map.getOrDefault(prefix[i],0)+1);
        }

        return cnt;

        // O(n^2) prefix + start / end
        // int cnt = 0 ;
        // int n = nums.length;
        // int [] prefix = new int[n];
        // prefix[0] = nums[0];
        // for(int i = 1 ; i < n ; i++){
        //     prefix[i] = nums[i] + prefix[i-1];
        // }
        // for(int start = 0 ; start < n ; start++){
        //     for(int end = start ;end < n ; end++){
        //         int sum = prefix[end] - (start > 0 ? prefix[start-1] : 0);
        //         if(sum == k) cnt++;
        //     }
        // }
        // return cnt;

        // O(n^2) start ind + end ind running sum
        // int cnt = 0;
        // int n = nums.length;
        // for(int start = 0 ; start < n ; start++){
        //     int sum = 0 ;
        //     for(int end = start ; end < n ; end++){
        //         sum+=nums[end];
        //         if(sum == k) cnt++;
        //     }
        // }
        // return cnt;

        // O(n^3)
        // METHOD set start and end indx then iterate
        // int cnt = 0 ;
        // int n = nums.length;
        // for(int start = 0 ; start < n ; start++){
        //     for(int end = start ; end < n ; end++){
        //         int sum = 0 ;
        //         for(int i = start ; i <= end ; i++){
        //             sum+=nums[i];
        //             // my mistake
        //             // if(sum == k) cnt++;

        //         }
        //             if(sum == k) cnt++;

        //     }
        // }
        // return cnt;
        // METHOD set size then iterate over sz subArray
        // O(n^3) number of subarray is O(n^3) but iterating each subArray is 0(n^3)
        //     int n = nums.length;
        //     int cnt =0;
        // for(int sz = 1 ; sz<= n ; sz++){
        //     for(int i = 0 ; i <= n - sz ; i++){
        //         int sum = 0;
        //         for(int j = i ; j < i + sz ; j++){
        //             sum+= nums[j];
        // my mistake
        //         if(sum == k) cnt++;

        //         }
        //         if(sum == k) cnt++;
        //     }
        // }
        // return cnt;

    }
}

// int cnt = 0;
// int n = nums.length;
// int [] arr = new int[n];
// arr[0] = nums[0];
// for(int i = 1 ; i < n ; i++ ){
//     arr[i] = arr[i-1]+nums[i];
// }

// for(int i = 0 ; i < n ;i++){
//     if(arr[i] == k){
//         cnt++;}
//         for(int j = 0 ; j < i ; j++){
//             if(arr[i]-arr[j]==k){
//                 cnt++;
//             }

// }
// }
// return cnt;

// for(int i = 0 ; i < n ; i++ ){
//     if(nums[i]==k){
//        cnt++;
//     }
//     int temp = nums[i];
//     for(int j= i+1 ; j < n ; j++){
//         if(temp+nums[j]==k){
//            cnt++;
//             temp+=nums[j];
//         }else{
//             temp+=nums[j];
//         }
//     }
// }

// return cnt;