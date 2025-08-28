package ru.otus;

import java.util.List;

public class AfterOne {


    public static List<Integer> newList(List<Integer> oldList){

        if (!oldList.contains(1)){
            throw new RuntimeException();
        }

        int indexlastOne = 0;

        for(int i = 0; i< oldList.size(); i++){
            if(oldList.get(i)==1){
                indexlastOne = i;
            }
        }

        List<Integer> newList = oldList.subList(indexlastOne+1, oldList.size());


        return newList;
    }
}
