package com.example;

public class OperationArithemetic {
    int a,b;

    public OperationArithemetic(int a,int b){
        this.a=a;
        this.b=b;
    }
    public int SousTractionPositive(){
        if(a>=0 && b>=0){
            if(a<b) return 0;
            else return a-b;
        }  
        else{
            throw new RuntimeException();
        }
    }
}
