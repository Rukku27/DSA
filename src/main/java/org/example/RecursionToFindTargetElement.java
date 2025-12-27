package org.example;

import java.util.ArrayList;

import static org.example.sortedOrNot.list;

public class RecursionToFindTargetElement {
    public static void main(String[] args) {
        int arr[] = {1,2,2,3,4};
        int target = 2;
        System.out.print(findAllindex(arr,target,0));
    }
    static ArrayList<Integer> findAllindex(int [] arr,int target,int index ) {
        ArrayList<Integer> list = new ArrayList<>();
        if(index == arr.length){
            return list;
        }
        if(arr[index]== target){
            list.add(index);
        }


         ArrayList<Integer> AnswerForBelowFun = new ArrayList<>(findAllindex(arr,target,index+1));
         list.addAll(AnswerForBelowFun);
         return list;
    }
}
