class KthLargest {

    private List<Integer> stream;
    private int kthLargest;

    public KthLargest(int k, int[] nums) {
        kthLargest=k;
        stream =  new ArrayList();
        for(int num: nums){
            stream.add(num);
        }
    }
    
    public int add(int val) {
        stream.add(val);
        Collections.sort(stream);
        return stream.get(stream.size()-kthLargest);

    }

    
}
