    // Algorithm:
    // 1. Divide numbers into 2 halves using 2 heaps.
    //    Left Max Heap stores smaller elements.
    //    Right Min Heap stores larger elements.

    // 2. While inserting a number:
    //    If left heap is empty or num > left.peek(),
    //    add it to the right heap because it belongs to the larger half.
    //    Otherwise, add it to the left heap.

    // 3. Balance both heaps after insertion.
    //    If left has more than one extra element, move its top to right.
    //    If right has more elements, move its top to left.

    // 4. Maintain left.size() == right.size()
    //    OR left.size() == right.size()+1.
    //    This ensures left has one extra element when total elements are odd.

    // 5. For even elements, median = average of both heap tops.
    //    For odd elements, median = top of left heap.

class MedianFinder {
    PriorityQueue<Integer> leftMaxHeap;
    PriorityQueue<Integer> rightMinHeap;

    public MedianFinder() {
        leftMaxHeap=new PriorityQueue<>((a,b)->b-a);
        rightMinHeap=new PriorityQueue<>();
    }
    
    public void addNum(int num) {
        if(leftMaxHeap.size()==0 || num>leftMaxHeap.peek()){
            rightMinHeap.add(num);
        }else{
            leftMaxHeap.add(num);
        }
        if(leftMaxHeap.size()-rightMinHeap.size()>1){
            rightMinHeap.add(leftMaxHeap.remove());
        }else if(rightMinHeap.size()>leftMaxHeap.size()){
            leftMaxHeap.add(rightMinHeap.remove());
        }
    }
    
    public double findMedian() {
        if(leftMaxHeap.size()==rightMinHeap.size()){
            return 1.0*(leftMaxHeap.peek()+rightMinHeap.peek())/2;
        }

        return leftMaxHeap.peek();
    }
}
