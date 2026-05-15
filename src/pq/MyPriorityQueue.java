// Name: Elise Fremberg
// Computing ID: kae6ja@virginia.edu
// Homework Name: HW12 - Priority Queues
// Resources used: ChatGPT (GBT-5) for debugging

package pq;

//gonna use an ArrayList for dynamic array storage
import java.util.ArrayList;
import java.util.Comparator;

public class MyPriorityQueue<T extends Comparable<T>> implements SimplePQ<T> {

    //place to store the heap elements using ArrayList
    private ArrayList<T> heap;

    //default constructor
    public MyPriorityQueue() {
        //creates an empty ArrayList to represent the heap
        heap = new ArrayList<>();
    }

    //override and implement add()
    @Override
    public void add(T t){
        //add to the end
        heap.add(t);
        //index of the added item
        int index = heap.size() - 1;

        //push the new node upward, swapping with its parent until it reaches the right location
        //while child > parent
        while (index > 0){
            //index of parent
            int parent = (index - 1) / 2;

            //if the added element has HIGHER priority (compareTo > 0), swap!
            if (heap.get(index).compareTo(heap.get(parent)) > 0){
                //temp variable with the added element
                T temp = heap.get(index);
                //swap!
                heap.set(index, heap.get(parent));
                heap.set(parent, temp);

                //update index
                index = parent;
            }
            //if element has lower prioirty than parent, then just break
            else{
                break;
            }

        }

    }

    //override/implement remove()
    @Override
    public T remove(){
        //check if heap size is 0
        if (heap.size() == 0){
            return null;
        }

        //highest priority item
        T root = heap.get(0);
        //last element, remove it bc we need the value and we are replacing the root
        T last = heap.remove(heap.size() - 1);

        //check if it only had one element
        if (heap.size() == 0){
            return root;
        }

        //set the root to be the root
        heap.set(0, last);

        //index of what we need to push downwards
        int index = 0;
        int size = heap.size();

        //move downwards to find the right spot for the value we moved to the root (while element is smaller than children)
        while (true){
            //from slides
            int left = (2 * index) + 1;
            int right = (2 * index) + 2;
            int largest = index;

            //if left child exist and is greater than current largest
            if (left < size && heap.get(left).compareTo(heap.get(largest)) > 0){
                largest = left;
            }

            //if right child exists and is greater than current largest
            if (right < size && heap.get(right).compareTo(heap.get(largest)) > 0){
                largest = right;
            }

            //if largest isn't the current index, swap
            if (largest != index){
                //temp to store the value we are moving down
                T temp = heap.get(index);
                //move the larger child up
                heap.set(index, heap.get(largest));
                //move current down
                heap.set(largest, temp);

                //update index of the element moving down
                index = largest;
            }
            //if it is in its right place, stop
            else{
                break;
            }
        }
        //return the removed root element
        return root;
    }

    //override/implement clear()
    @Override
    public void clear(){
        //clears the entire heap and remove all elements
        heap.clear();
    }

    //override/implement contains()
    @Override
    public  boolean contains(Object o){
        //use arraylist contains method
        return heap.contains(o);
    }

    //override/implement peek()
    @Override
    public T peek(){
        //check in null
        if (heap.size() == 0){
            return null;
        }
        //else return highest priority (root)
        return heap.get(0);
    }

    //override/implement size()
    @Override
    public int size(){
        //returns current size of heap
        return heap.size();
    }
}
