package org.example;

import java.util.ArrayList;

public class sortedOrNot {
    public static void main(String[] args) {
        int nums[] = {1, 15, 15, 3, 4};
        int target = 15;
        System.out.println(searchRange(nums,target));
    }
    public static ArrayList<Integer> searchRange(int[] nums, int target){
        sorted(nums,target,0);

        return list;


    }

    static ArrayList<Integer> list = new ArrayList<>();
    public static void  sorted(int[] nums, int target,int index){
        if(index == nums.length){
            return;
        }
        if(nums[index] == target ){
             list.add(index);
        }

        sorted(nums,target,index+1);
    }
}
