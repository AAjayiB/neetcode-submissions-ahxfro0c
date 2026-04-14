class Solution {
    public int[] topKFrequent(int[] nums, int k) {

        // count each element
        HashMap<Integer,Integer> freq = new HashMap<>();
        for(int num: nums){
            freq.put(num, freq.getOrDefault(num,0) +1);
        }
        // create the bucket
        List<int[]> bucket = new ArrayList<>();
        
        // add each value to the list;
        for(var entry: freq.entrySet()){
            bucket.add(new int[] {entry.getValue(), entry.getKey()});
        }
        // sort by descending value
        bucket.sort((a,b) -> b[0] - a[0]);

        int[] res=new int[k];
        for(int i=0;i<k;i++){
            res[i]=bucket.get(i)[1];
        }
        return res;

        

        

        
    }
}
