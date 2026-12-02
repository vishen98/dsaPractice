package com.dsaJava.StacksAndQueues.CustomStacks;

public class CustomDynamicStack extends CustomStack{

    public CustomDynamicStack() {
        super(); // it will call CustomStack();
    }

    public CustomDynamicStack(int size) {
        super(size); // it will call CustomStack(int size);
    }

    @Override
    public boolean push(int item) {
        //this takes care of it being full
        if(this.isFull()){
            //double the array size
            int[] temp = new int[data.length *2];

            //copy all previous items in new array
            for (int i = 0; i < data.length; i++) {
                temp[i] = data[i];
            }
//            System.arraycopy(data,0,temp,0,data.length);
            data = temp;
        }
        // at this point we know that array is not full so noramally insert like super class
        //insert items
        return super.push(item);
    }
}
