class KthLargest {
    private int[] nums;
    private Queue<Integer> minHeap = new PriorityQueue<>();
    private int k;

    public KthLargest(int k, int[] nums) {
        minHeap = new PriorityQueue<>();
        this.nums = nums;
        this.k = k;
        for(int num : nums) {
              addToMinHeap(k, num);
        }
    }
    
    public int add(int val) {
        addToMinHeap(k, val);        
        return minHeap.peek();        
    }

    void addToMinHeap(int k, int num){
        if(minHeap.size() >= k) {
            if(minHeap.peek() < num) {
                minHeap.remove();
                minHeap.add(num);
            }
        } else{
            minHeap.add(num);
        }
    }
}
