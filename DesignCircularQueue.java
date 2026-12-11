class MyCircularQueue {
int [] arr;
int front;
int rear;
int size;
int capacity;

    public MyCircularQueue(int k) {
        arr = new int[k];
        front=rear=-1;
        size=0;
        capacity = k;

    }
    
    public boolean enQueue(int value) {

        if(isFull())  return false;

        size++;
        if(front == -1){
            front=rear=0;
            arr[front]=value;
            return true;
        }

        rear=(rear+1)%capacity;
        arr[rear]=value;
        return true;
        
    }
    
    public boolean deQueue() {
        if(front == -1) return false;

        size--;
        int removed = arr[front];
        
        if(front == rear){

         front=rear=-1;
         return true;
        }
        front=(front+1)%capacity;

        return true;

    }
    
    public int Front() {
        if(size==0) return -1;
        return arr[front];
    }
    
    public int Rear() {
        if(size==0) return -1;
        return arr[rear];
    }
    
    public boolean isEmpty() {
       return size == 0;
    }
    
    public boolean isFull() {
        return size == capacity;
    }
}

