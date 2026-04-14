class KthLargest {

    private PriorityQueue<Integer> stream;
    private int k;

    public KthLargest(int k, int[] nums) {
        this.k=k;
        stream =  new PriorityQueue();
        for(int num: nums){
            addHelper(num);
        }
    }
    
    public int add(int val) {
        addHelper(val);
        return stream.peek();
    }

    private void addHelper(int val){
        if(stream.size()<this.k){
            stream.offer(val);
        }

        else if(stream.size()>=this.k && val > stream.peek()){
            stream.poll();
            stream.offer(val);
        }
        
    }
}
