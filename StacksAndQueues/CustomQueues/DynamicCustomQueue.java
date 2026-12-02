package com.dsaJava.StacksAndQueues.CustomQueues;

public class DynamicCustomQueue extends CustomCircularQueue{

    public DynamicCustomQueue(){
        super();
    }

    public DynamicCustomQueue(int size){
        super(size);
    }

    @Override
    public boolean insert(int item) {
        //this takes care of it being full
        if(this.isFull()){
            //double the array size
            int[] temp = new int[data.length *2];

            //copy all previous items in new array
            for (int i = 0; i < data.length; i++) {
                temp[i] = data[(front + i) % data.length];
            }
            front = 0;
            end = data.length;
//            System.arraycopy(data,0,temp,0,data.length);
            data = temp;
        }
        // at this point we know that array is not full so noramally insert like super class
        //insert items
        return super.insert(item);
    }
}
