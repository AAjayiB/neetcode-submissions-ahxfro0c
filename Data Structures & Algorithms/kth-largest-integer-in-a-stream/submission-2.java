class KthLargest {

    private PriorityQueue<Integer> stream;
    private int kthLargest;

    public KthLargest(int k, int[] nums) {
        kthLargest=k;
        stream =  new PriorityQueue(k);
        for(int num: nums){
            addHelper(num);
        }
    }
    
    public int add(int val) {
        addHelper(val);
        return stream.peek();
    }

    private void addHelper(int val){
        if(stream.size()<kthLargest){
            stream.offer(val);
        }

        else if(stream.size()>=kthLargest && val > stream.peek()){
            stream.poll();
            stream.offer(val);
        }
        
    }
}
