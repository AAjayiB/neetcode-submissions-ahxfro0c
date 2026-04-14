class KthLargest {

    private PriorityQueue<Integer> minHeap;
    private int k;

    public KthLargest(int k, int[] nums) {
        this.k=k;
        minHeap =  new PriorityQueue();
        for(int num: nums){
            add(num);
        }
    }
    
    public int add(int val) {
        if(minHeap.size()<this.k){
            minHeap.offer(val);
        }
        else if(minHeap.size()>=this.k && val > minHeap.peek()){
            minHeap.poll();
            minHeap.offer(val);
        }
        return minHeap.peek();
    }

   
}
